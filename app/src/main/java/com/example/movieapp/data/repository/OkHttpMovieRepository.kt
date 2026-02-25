//package com.example.movieapp.data.okhttp
//
//import android.util.Log
//import com.example.movieapp.data.models.CastMember
//import com.example.movieapp.data.models.Movie
//import kotlinx.coroutines.Dispatchers
//import kotlinx.coroutines.withContext
//import okhttp3.Request
//import org.json.JSONArray
//import org.json.JSONObject
//
//class OkHttpMovieRepository {
//
//    suspend fun fetchMovies(): List<Movie> {
//        return withContext(Dispatchers.IO) {
//            try {
//                val url = OkHttpClientProvider.BASE_URL + OkHttpClientProvider.MOVIE_ENDPOINT
//
//                val request = Request.Builder()
//                    .url(url)
//                    .build()
//                val response = OkHttpClientProvider.client.newCall(request).execute()
//                val jsonString = response.body?.string()
//
//                if (jsonString != null) {
//                    parseJson(jsonString)
//                } else {
//                    emptyList()
//                }
//            } catch (e: Exception) {
//                Log.e("OkHttpRepo", "Lỗi gọi API: ${e.message}")
//                emptyList()
//            }
//        }
//    }
//
//    private fun parseJson(jsonString: String): List<Movie> {
//        val list = mutableListOf<Movie>()
//        try {
//            val jsonObject = JSONObject(jsonString)
//            val jsonArray = jsonObject.optJSONArray("movies") ?: JSONArray(jsonString)
//
//            for (i in 0 until jsonArray.length()) {
//                val item = jsonArray.getJSONObject(i)
//                val title = item.optString("title", item.optString("name"))
//                val imageUrl = item.optString("imageUrl")
//                val rating = item.optString("rating").toFloatOrNull() ?: 0f
//                val desc = item.optString("description", "No description")
//
//                val castList = mutableListOf<CastMember>()
//                val castArray = item.optJSONArray("cast")
//                if (castArray != null) {
//                    for (j in 0 until castArray.length()) {
//                        val castObj = castArray.getJSONObject(j)
//                        castList.add(
//                            CastMember(
//                                castObj.optString("name"),
//                                castObj.optString("imageUrl")
//                            )
//                        )
//                    }
//                }
//                list.add(Movie(title, imageUrl, rating, desc, castList))
//            }
//        } catch (e: Exception) {
//            Log.e("OkHttpRepo", "Lỗi parse JSON: ${e.message}")
//        }
//        return list
//    }
//}