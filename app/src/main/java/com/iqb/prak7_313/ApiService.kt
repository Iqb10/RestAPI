import com.iqb.prak7_313.Book
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

interface ApiService {

    @GET("books")
    fun getBooks(): Call<List<Book>>

    companion object {
        private const val BASE_URL = "https://potterapi-fedeperin.vercel.app/en/"

        fun create(): ApiService {
            val retrofit = Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build()

            return retrofit.create(ApiService::class.java)
        }
    }
}
