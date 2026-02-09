package com.example.havendaxa_attendance.Model

import com.google.gson.annotations.SerializedName


// This class represents a single advance transaction as returned by the API

data class AdvanceResponse( // Rename to avoid confusion with AdvanceTransaction if needed, or unify
    @SerializedName("id"          ) var id          : String? = null,
    @SerializedName("empid"       ) var empid       : String? = null,
    @SerializedName("amount"      ) var amount      : String? = null,
    @SerializedName("paymentto"   ) var paymentto   : String? = null,
    @SerializedName("paymentmode" ) var paymentmode : String? = null,
    @SerializedName("entrydate"   ) var entrydate   : String? = null,
    @SerializedName("entrytime"   ) var entrytime   : String? = null


)


// This will be the data class used in your UI, similar to your TransactionItem
data class AdvanceTransaction(
    val id: String?,
    val empid: String?,
    val amount: String,
    val paymentto: String?,
    val paymentmode: String?,
    val entrydate: String?,
    val entrytime: String?
)

// Extension function to convert API response to UI model
fun AdvanceResponse.toAdvanceTransaction(): AdvanceTransaction {
    return AdvanceTransaction(
        amount = this.amount.toString(),
        paymentto = this.paymentto,
        id = this.id,
        empid = empid,
        paymentmode = paymentmode,
        entrydate = entrydate,
        entrytime = entrytime,
    )
}
