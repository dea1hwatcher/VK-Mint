package com.vkmint.common.materialpopupmenu.builder

import androidx.annotation.StringRes
import com.vkmint.common.materialpopupmenu.MaterialPopupMenu
import com.vkmint.common.materialpopupmenu.MaterialPopupMenuBuilder

/**
 * Builder class to create a [MaterialPopupMenu.PopupMenuCheckboxItem].
 */
class CheckboxItemBuilder private constructor(override val data: MaterialPopupMenuBuilder.CheckboxItem.Data) :
    ToggleItemBuilder<CheckboxItemBuilder>() {
    constructor(label: CharSequence) : this(MaterialPopupMenuBuilder.CheckboxItem.Data(label))
    constructor(@StringRes labelRes: Int) : this(MaterialPopupMenuBuilder.CheckboxItem.Data(labelRes))

    override fun self() = this
    override fun build(): MaterialPopupMenu.PopupMenuCheckboxItem =
        MaterialPopupMenu.PopupMenuCheckboxItem(data, resolveOnShowCallback())
}