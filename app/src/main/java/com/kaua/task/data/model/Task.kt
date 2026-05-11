package com.kaua.task.data.model

import android.os.Parcelable
import kotlinx.android.parcel.Parcelize

@Parcelize
class Task (
    val id: String ,
    val description: String,
    val status: Status = Status.TODO
) : Parcelable