import android.util.Log
import androidx.compose.runtime.*
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.havendaxa_attendance.Data.AttendanceResponse
import com.example.havendaxa_attendance.objectt.RetrofitClientApi
import com.google.gson.Gson
import kotlinx.coroutines.launch
import okhttp3.ResponseBody
import java.lang.Exception

class AttendanceViewModel : ViewModel() {

    private val _attendance = MutableLiveData<AttendanceResponse?>()
    val attendance: LiveData<AttendanceResponse?> = _attendance

    private val _isLoading = MutableLiveData(false)
    val isLoading: LiveData<Boolean> = _isLoading

    fun fetchAttendance(empId: String, date: String) {
        viewModelScope.launch {
            _isLoading.value = true

            try {
                val responseBody: ResponseBody = RetrofitClientApi.api.getDailyAttendance(empId, date)
                val raw = responseBody.string()

                // Extract JSON between <pre>...</pre>
                val json = raw.substringAfter("<pre>").substringBefore("</pre>").trim()

                val parsed = Gson().fromJson(json, AttendanceResponse::class.java)
                _attendance.postValue(parsed)  // Post to LiveData

            } catch (e: kotlin.Exception) {
                Log.e("AttendanceViewModel", "Error: ${e.message}")
            }finally {
                _isLoading.value = false

            }
        }
    }
}