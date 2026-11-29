#include <jni.h>
#include <cstdint>
#include <cstdlib>
#include <cstring>
#include <lz4.h>
#include <iostream>
#include <list>
#include <vector>
#include <pthread.h>
#include <unistd.h>
#include <utility>
#include "hash/sha1.hpp"
#include "hash/crc.hpp"
#include "fenrir_native.h"

class StringExist {
public:
    explicit StringExist(bool useMutex) {
        if (useMutex) {
            mutexCreated = pthread_mutex_init(&lock, nullptr) == 0;
        } else {
            mutexCreated = false;
        }
    }

    ~StringExist() {
        if (mutexCreated) {
            pthread_mutex_destroy(&lock);
            mutexCreated = false;
        }
    }

    void clear() {
        toggleMutex(true);
        content.clear();
        toggleMutex(false);
    }

    void insert(const std::string &name) {
        toggleMutex(true);
        content.push_back(name);
        toggleMutex(false);
    }

    void remove(const std::string &name) {
        toggleMutex(true);
        content.remove(name);
        toggleMutex(false);
    }

    bool has(const std::string &name, bool contains) {
        bool ret = false;
        toggleMutex(true);

        for (auto &i: content) {
            if (contains ? i.find(name) != std::string::npos : i == name) {
                ret = true;
                break;
            }
        }
        toggleMutex(false);
        return ret;
    }

    void toggleMutex(bool block) {
        if (mutexCreated) {
            block ? pthread_mutex_lock(&lock) : pthread_mutex_unlock(&lock);
        }
    }

private:
    std::list<std::string> content;
    bool mutexCreated;
    pthread_mutex_t lock{};
};

/*
static std::string base36_encode_digit(uint64_t id) {
    std::ostringstream s;
    char digit;
    while (id != 0) {
        digit = char(id % 36);
        if (digit < 10)
            s.put('0' + digit);
        else
            s.put('a' + (digit - 10));
        id /= 36;
    }
    if (s.str().empty()) {
        s.put('0');
    }
    return s.str();
}
*/

extern "C" JNIEXPORT jlong JNICALL
Java_dev_ragnarok_fenrir_module_StringExist_init(JNIEnv *, jobject, jboolean useMutex) {
    return reinterpret_cast<jlong>(new StringExist(useMutex));
}

extern "C" JNIEXPORT void JNICALL
Java_dev_ragnarok_fenrir_module_StringExist_destroy(JNIEnv *, jobject, jlong pointer) {
    if (!pointer) {
        return;
    }
    delete reinterpret_cast<StringExist *>(pointer);
}

extern "C" JNIEXPORT void JNICALL
Java_dev_ragnarok_fenrir_module_StringExist_clear(JNIEnv *, jobject, jlong pointer) {
    if (!pointer) {
        return;
    }
    auto *content = reinterpret_cast<StringExist *>(pointer);
    content->clear();
}

extern "C" JNIEXPORT void JNICALL
Java_dev_ragnarok_fenrir_module_StringExist_insert(JNIEnv *env, jobject, jlong pointer,
                                                   jstring value) {
    if (!pointer) {
        return;
    }
    char const *textString = SafeGetStringUTFChars(env, value, nullptr);
    if (!textString) {
        return;
    }
    std::string v = textString;
    env->ReleaseStringUTFChars(value, textString);
    auto *content = reinterpret_cast<StringExist *>(pointer);
    content->insert(v);
}

extern "C" JNIEXPORT void JNICALL
Java_dev_ragnarok_fenrir_module_StringExist_delete(JNIEnv *env, jobject, jlong pointer,
                                                   jstring value) {
    if (!pointer) {
        return;
    }
    char const *textString = SafeGetStringUTFChars(env, value, nullptr);
    if (!textString) {
        return;
    }
    std::string v = textString;
    env->ReleaseStringUTFChars(value, textString);
    auto *content = reinterpret_cast<StringExist *>(pointer);
    content->remove(v);
}

extern "C" JNIEXPORT jboolean JNICALL
Java_dev_ragnarok_fenrir_module_StringExist_has(JNIEnv *env, jobject, jlong pointer, jstring value,
                                                jboolean contains) {
    if (!pointer) {
        return false;
    }
    char const *textString = SafeGetStringUTFChars(env, value, nullptr);
    if (!textString) {
        return false;
    }
    std::string v = textString;
    env->ReleaseStringUTFChars(value, textString);
    auto *content = reinterpret_cast<StringExist *>(pointer);
    return content->has(v, contains);
}

extern "C" JNIEXPORT void JNICALL
Java_dev_ragnarok_fenrir_module_StringExist_lockMutex(JNIEnv *, jobject, jlong pointer,
                                                      jboolean lock) {
    if (!pointer) {
        return;
    }
    auto *content = reinterpret_cast<StringExist *>(pointer);
    content->toggleMutex(lock);
}

extern "C" JNIEXPORT jlong JNICALL
Java_dev_ragnarok_fenrir_module_BufferWriteNative_allocateBuffer(JNIEnv *, jobject, jint size) {
    auto *buf = new std::string();
    if (size > 0) {
        buf->reserve(static_cast<size_t>(size));
    }
    return reinterpret_cast<jlong>(buf);
}

extern "C" JNIEXPORT void JNICALL
Java_dev_ragnarok_fenrir_module_BufferWriteNative_putByteArray(JNIEnv *env, jobject, jlong pointer,
                                                               jbyteArray array, jint size) {
    if (!pointer || !array || size <= 0) {
        return;
    }
    jint length = env->GetArrayLength(array);
    if (length < size) {
        LOGE("%s %d %d", "Size error", length, size);
        return;
    }
    jboolean isCopy = JNI_FALSE;
    jbyte *buf = env->GetByteArrayElements(array, &isCopy);
    if (!buf) {
        return;
    }

    auto *bufPointer = reinterpret_cast<std::string *>(pointer);
    if (bufPointer->capacity() < bufPointer->size() + static_cast<size_t>(size)) {
        bufPointer->reserve(bufPointer->size() + static_cast<size_t>(size) + 8196);
    }
    bufPointer->append(reinterpret_cast<const char *>(buf), static_cast<size_t>(size));
    env->ReleaseByteArrayElements(array, buf, JNI_ABORT);
}

extern "C" JNIEXPORT jbyteArray JNICALL
Java_dev_ragnarok_fenrir_module_BufferWriteNative_compressLZ4Buffer(JNIEnv *env, jobject,
                                                                    jlong pointer) {
    if (!pointer) {
        return nullptr;
    }
    auto *bufPointer = reinterpret_cast<std::string *>(pointer);
    if (bufPointer->empty() || bufPointer->size() > 64U * 1024U * 1024U) {
        return nullptr;
    }
    int srcSize = static_cast<int>(bufPointer->size());
    int cnt = LZ4_compressBound(srcSize);
    if (cnt <= 0) {
        return nullptr;
    }
    MY_LZ4HDR_PUSH hdr = {};
    memcpy(hdr.hdr, MY_LZ4_HEADER, MY_LZ4_HEADER_LENGTH);
    hdr.size = static_cast<uint32_t>(bufPointer->size());

    std::vector<char> out;
    out.resize(static_cast<size_t>(cnt) + sizeof(MY_LZ4HDR_PUSH));
    int compressed = LZ4_compress_default(bufPointer->data(),
                                          out.data() + sizeof(MY_LZ4HDR_PUSH),
                                          srcSize, cnt);
    if (compressed <= 0) {
        return nullptr;
    }
    memcpy(out.data(), &hdr, sizeof(MY_LZ4HDR_PUSH));
    auto totalSize = static_cast<jsize>(compressed) + static_cast<jsize>(sizeof(MY_LZ4HDR_PUSH));
    auto d = env->NewByteArray(totalSize);
    if (!d) {
        return nullptr;
    }
    env->SetByteArrayRegion(d, 0, totalSize, reinterpret_cast<const jbyte *>(out.data()));
    return d;
}

extern "C" JNIEXPORT jbyteArray JNICALL
Java_dev_ragnarok_fenrir_module_BufferWriteNative_deCompressLZ4Buffer(JNIEnv *env, jobject,
                                                                      jlong pointer) {
    if (!pointer) {
        return nullptr;
    }
    auto *bufPointer = reinterpret_cast<std::string *>(pointer);
    if (bufPointer->size() <= sizeof(MY_LZ4HDR_PUSH) ||
        memcmp(bufPointer->data(), MY_LZ4_HEADER, MY_LZ4_HEADER_LENGTH) != 0) {
        return nullptr;
    }
    MY_LZ4HDR_PUSH hdr = {};
    memcpy(&hdr, bufPointer->data(), sizeof(MY_LZ4HDR_PUSH));
    if (hdr.size == 0 || hdr.size > 64U * 1024U * 1024U) {
        return nullptr;
    }
    std::vector<char> out(hdr.size);
    int decompressed = LZ4_decompress_safe(bufPointer->data() + sizeof(MY_LZ4HDR_PUSH),
                                           out.data(),
                                           static_cast<int>(bufPointer->size() - sizeof(MY_LZ4HDR_PUSH)),
                                           static_cast<int>(hdr.size));
    if (decompressed < 0 || static_cast<uint32_t>(decompressed) > hdr.size) {
        return nullptr;
    }

    auto d = env->NewByteArray(static_cast<jsize>(decompressed));
    if (!d) {
        return nullptr;
    }
    env->SetByteArrayRegion(d, 0, static_cast<jsize>(decompressed),
                            reinterpret_cast<const jbyte *>(out.data()));
    return d;
}

extern "C" JNIEXPORT void JNICALL
Java_dev_ragnarok_fenrir_module_BufferWriteNative_putChar(JNIEnv *, jobject, jlong pointer,
                                                          jbyte value) {
    if (!pointer) {
        return;
    }

    auto *bufPointer = reinterpret_cast<std::string *>(pointer);
    if (bufPointer->capacity() < bufPointer->size() + 1) {
        bufPointer->reserve(bufPointer->size() + 1 + 8196);
    }
    bufPointer->push_back(static_cast<char>(value));
}

extern "C" JNIEXPORT void JNICALL
Java_dev_ragnarok_fenrir_module_BufferWriteNative_endString(JNIEnv *, jobject, jlong pointer) {
    if (!pointer) {
        return;
    }
    // std::string guarantees a trailing '\0' at data()[size()] without altering size().
    auto *bufPointer = reinterpret_cast<std::string *>(pointer);
    bufPointer->c_str();
}

extern "C" JNIEXPORT jint JNICALL
Java_dev_ragnarok_fenrir_module_BufferWriteNative_bufferSize(JNIEnv *, jobject, jlong pointer) {
    if (!pointer) {
        return 0;
    }

    auto *bufPointer = reinterpret_cast<std::string *>(pointer);
    return static_cast<jint>(bufPointer->size());
}

extern "C" JNIEXPORT void JNICALL
Java_dev_ragnarok_fenrir_module_BufferWriteNative_releaseBuffer(JNIEnv *, jobject, jlong pointer) {
    if (!pointer) {
        return;
    }

    delete reinterpret_cast<std::string *>(pointer);
}

extern "C" JNIEXPORT jstring JNICALL
Java_dev_ragnarok_fenrir_module_StringHash_getSha1(JNIEnv *env, jobject, jstring value) {
    char const *textString = SafeGetStringUTFChars(env, value, nullptr);
    if (!textString) {
        return env->NewStringUTF("error");
    }
    std::string v = textString;
    env->ReleaseStringUTFChars(value, textString);
    return env->NewStringUTF(SHA1::from_string(v).c_str());
}

extern "C" JNIEXPORT jstring JNICALL
Java_dev_ragnarok_fenrir_module_StringHash_getSha1ByteArray(JNIEnv *env, jobject,
                                                            jbyteArray value) {
    if (!value) {
        return env->NewStringUTF("error");
    }
    jboolean isCopy = JNI_FALSE;
    jint length = env->GetArrayLength(value);
    if (length < 0) {
        return env->NewStringUTF("error");
    }
    jbyte *buf = env->GetByteArrayElements(value, &isCopy);

    if (!buf) {
        return env->NewStringUTF("error");
    }
    std::string v(reinterpret_cast<const char *>(buf), static_cast<size_t>(length));
    env->ReleaseByteArrayElements(value, buf, JNI_ABORT);
    return env->NewStringUTF(SHA1::from_string(v).c_str());
}

extern "C" JNIEXPORT jint JNICALL
Java_dev_ragnarok_fenrir_module_StringHash_getCRC32(JNIEnv *env, jobject,
                                                    jstring value) {
    char const *textString = SafeGetStringUTFChars(env, value, nullptr);
    if (!textString) {
        return 0;
    }
    std::string v = textString;
    env->ReleaseStringUTFChars(value, textString);
    return CRC::crc32(v);
}