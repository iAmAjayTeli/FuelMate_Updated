package com.example.fuelmate.models

import android.os.Parcel
import android.os.Parcelable

data class BillingAddressHelper(
    val firstName: String?,
    val lastName: String?,
    val emailAddress: String?,
    val phoneNumber: String?,
    val state: String?,
    val city: String?,
    val pinCode: String?,
    val totalCharges:String?
):Parcelable {
    constructor(parcel: Parcel) : this(
        parcel.readString(),
        parcel.readString(),
        parcel.readString(),
        parcel.readString(),
        parcel.readString(),
        parcel.readString(),
        parcel.readString(),
        parcel.readString()
    ) {
    }

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeString(firstName)
        parcel.writeString(lastName)
        parcel.writeString(emailAddress)
        parcel.writeString(phoneNumber)
        parcel.writeString(state)
        parcel.writeString(city)
        parcel.writeString(pinCode)
        parcel.writeString(totalCharges)
    }

    override fun describeContents(): Int {
        return 0
    }

    companion object CREATOR : Parcelable.Creator<BillingAddressHelper> {
        override fun createFromParcel(parcel: Parcel): BillingAddressHelper {
            return BillingAddressHelper(parcel)
        }

        override fun newArray(size: Int): Array<BillingAddressHelper?> {
            return arrayOfNulls(size)
        }
    }
}

