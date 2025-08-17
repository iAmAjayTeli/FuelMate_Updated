package com.example.fuelmate.models

import android.os.Parcel
import android.os.Parcelable
import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "Order_Table")
data class Cart(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val fuelImage: Int,
    val fuelName: String?,
    val fuelQuantity: String?,
    val fuelPrice: String?
):Parcelable {
    constructor(parcel: Parcel) : this(
        parcel.readInt(),
        parcel.readInt(),
        parcel.readString(),
        parcel.readString(),
        parcel.readString()
    ) {
    }

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeInt(id)
        parcel.writeInt(fuelImage)
        parcel.writeString(fuelName)
        parcel.writeString(fuelQuantity)
        parcel.writeString(fuelPrice)
    }

    override fun describeContents(): Int {
        return 0
    }

    companion object CREATOR : Parcelable.Creator<Cart> {
        override fun createFromParcel(parcel: Parcel): Cart {
            return Cart(parcel)
        }

        override fun newArray(size: Int): Array<Cart?> {
            return arrayOfNulls(size)
        }
    }
}