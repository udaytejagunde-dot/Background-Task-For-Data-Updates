package uday.example.myapplication15

import retrofit2.Response
import retrofit2.http.GET

interface ApiService {
    @GET("todos/1")
    suspend fun getData(): Response<Any>
}
