#include <jni.h>
#include <cstdint>
#include <cstdlib>
#include <cstring>
#include <thread>
#include <iostream>
#include <list>
#include <filesystem>
#include <system_error>
#include "fenrir_native.h"

static void
listDirRecursive(JNIEnv *env, const std::string &name, jobject listener, jmethodID onEntry,
                 int64_t pointer) {
    std::error_code ec;
    auto it = std::filesystem::directory_iterator(
            name, std::filesystem::directory_options::skip_permission_denied, ec);
    if (ec) {
        return;
    }
    const auto end = std::filesystem::directory_iterator();
    for (; !ec && it != end; it.increment(ec)) {
        const auto &entry = *it;
        const std::string fileName = entry.path().filename().string();
        if (fileName == "." || fileName == "..") {
            continue;
        }
        std::error_code typeEc;
        if (entry.is_directory(typeEc)) {
            listDirRecursive(env, entry.path().string(), listener, onEntry, pointer);
            if (env->ExceptionCheck()) {
                return;
            }
        } else if (entry.is_regular_file(typeEc)) {
            if (listener != nullptr && onEntry != nullptr) {
                jstring entryStr = env->NewStringUTF(entry.path().string().c_str());
                if (entryStr != nullptr) {
                    env->CallVoidMethod(listener, onEntry, entryStr);
                    env->DeleteLocalRef(entryStr);
                    if (env->ExceptionCheck()) {
                        return;
                    }
                }
            } else if (pointer != 0) {
                auto *dt = reinterpret_cast<std::list<std::string> *>(pointer);
                dt->push_back(entry.path().string());
            }
        }
    }
}

extern "C" JNIEXPORT void JNICALL
Java_dev_ragnarok_fenrir_module_FileUtils_listDirRecursiveNative(JNIEnv *env, jobject, jstring dir,
                                                                 jobject listener) {
    char const *dirString = SafeGetStringUTFChars(env, dir, nullptr);
    if (!dirString) {
        return;
    }
    std::string v = dirString;
    env->ReleaseStringUTFChars(dir, dirString);
    if (!listener) {
        return;
    }
    jclass ref = env->GetObjectClass(listener);
    if (!ref) {
        return;
    }
    jmethodID onEntry = env->GetMethodID(ref, "onEntry", "(Ljava/lang/String;)V");
    env->DeleteLocalRef(ref);
    if (!onEntry || env->ExceptionCheck()) {
        return;
    }
    listDirRecursive(env, v, listener, onEntry, 0);
}

extern "C" JNIEXPORT void JNICALL
Java_dev_ragnarok_fenrir_module_FileUtils_listDirRecursiveNativePointer(JNIEnv *env, jobject,
                                                                        jstring dir,
                                                                        jlong pointer) {
    char const *dirString = SafeGetStringUTFChars(env, dir, nullptr);
    if (!dirString) {
        return;
    }
    std::string v = dirString;
    env->ReleaseStringUTFChars(dir, dirString);
    listDirRecursive(env, v, nullptr, nullptr, pointer);
}

extern "C" JNIEXPORT jint JNICALL
Java_dev_ragnarok_fenrir_module_FileUtils_getThreadsCountNative(JNIEnv *, jobject) {
    return (jint) std::thread::hardware_concurrency();
}