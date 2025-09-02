package com.hckim.exchangemate.remote

interface RemoteMapper<DataModel> {
    fun toData(): DataModel
}
