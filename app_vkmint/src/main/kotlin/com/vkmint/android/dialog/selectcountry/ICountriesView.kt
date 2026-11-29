package com.vkmint.android.dialog.selectcountry

import com.vkmint.android.fragment.base.core.IErrorView
import com.vkmint.android.fragment.base.core.IMvpView
import com.vkmint.android.model.database.Country

interface ICountriesView : IMvpView, IErrorView {
    fun displayData(countries: List<Country>)
    fun notifyDataSetChanged()
    fun displayLoading(loading: Boolean)
    fun returnSelection(country: Country)
}