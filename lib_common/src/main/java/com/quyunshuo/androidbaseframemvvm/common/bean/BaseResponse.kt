package com.quyunshuo.androidbaseframemvvm.common.bean

import com.google.gson.annotations.SerializedName

data class BaseResponse<T> (
    val `data`: T,
    @SerializedName("errorCode") val code: Int,
    @SerializedName("errorMsg") val msg: String
)