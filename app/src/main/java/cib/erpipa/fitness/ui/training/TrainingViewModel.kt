package cib.erpipa.fitness.ui.training

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import cib.erpipa.fitness.data.Exercise
import cib.erpipa.fitness.data.ExerciseApiClient
import cib.erpipa.fitness.data.ExerciseResponse
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class TrainingViewModel : ViewModel() {
    var exercises by mutableStateOf<List<Exercise>>(emptyList())
        private set
    var isLoading by mutableStateOf(false)
        private set
    var error by mutableStateOf<String?>(null)
        private set

    var hasNextPage by mutableStateOf(true)
        private set

    private var nextCursor: String? = null
    private var activeCall: Call<ExerciseResponse>? = null

    init { loadMore() }

    fun loadExercises() {
        nextCursor = null
        hasNextPage = true
        exercises = emptyList()
        loadMore()
    }

    fun loadMore() {
        if (isLoading || !hasNextPage) return
        isLoading = true
        error = null

        val call = ExerciseApiClient.service.getExercises(after = nextCursor)
        activeCall = call
        call.enqueue(object : Callback<ExerciseResponse> {
            override fun onResponse(
                call: Call<ExerciseResponse>,
                response: Response<ExerciseResponse>
            ) {
                val body = response.body()
                if (response.isSuccessful && body != null && body.success) {
                    exercises = (exercises + body.data)
                        .distinctBy { it.exerciseId }
                    val cursor = body.meta.nextCursor
                    hasNextPage = body.meta.hasNextPage &&
                            cursor != null && cursor != nextCursor
                    nextCursor = cursor
                } else {
                    error = "Error HTTP:${response.code()}"
                }
                isLoading = false
            }

            override fun onFailure(call: Call<ExerciseResponse>, t: Throwable) {
                if (!call.isCanceled) error = t.message ?: "Error de connexió"
                isLoading = false
            }
        })
    }

    override fun onCleared() {
        activeCall?.cancel()
        super.onCleared()
    }
}
