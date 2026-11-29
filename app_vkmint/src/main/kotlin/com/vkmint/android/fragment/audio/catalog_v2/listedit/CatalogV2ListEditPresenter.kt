package com.vkmint.android.fragment.audio.catalog_v2.listedit

import com.vkmint.android.fragment.base.core.AbsPresenter
import com.vkmint.android.settings.Settings
import com.vkmint.android.swap

class CatalogV2ListEditPresenter :
    AbsPresenter<ICatalogV2ListEditView>() {
    private val data: ArrayList<Int> = ArrayList(Settings.get().main().catalogV2ListSort)

    override fun onGuiCreated(viewHost: ICatalogV2ListEditView) {
        super.onGuiCreated(viewHost)
        viewHost.displayData(data)
    }

    private fun save() {
        Settings.get().main().catalogV2ListSort = data
    }

    fun fireSaveClick() {
        save()
        view?.goBackAndApplyChanges()
    }

    fun fireItemMoved(fromPosition: Int, toPosition: Int) {
        if (fromPosition < toPosition) {
            for (i in fromPosition until toPosition) {
                data.swap(i, i + 1)
            }
        } else {
            for (i in fromPosition downTo toPosition + 1) {
                data.swap(i, i - 1)
            }
        }
    }

}
