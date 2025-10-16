
import com.example.catfactssharedviewmodel.CatFact
import com.example.catfactssharedviewmodel.CatFactService

interface CatRepository {
    suspend fun getCatFact(): CatFact
}

class DefaultCatRepository(
    private val service: CatFactService
): CatRepository {

    override suspend fun getCatFact(): CatFact {
        val response = service.getCatFact()
        return CatFact(fact = response.fact)
    }
}