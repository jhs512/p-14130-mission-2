import com.WiseSaying
import kotlin.collections.remove

class WiseSayingRepository {
	private var createNumber = 0
	private val wiseSayings = mutableListOf<WiseSaying>()

	fun save(content: String, writer: String): Int {
		val wiseSaying = WiseSaying(++createNumber, content, writer)
		wiseSayings.add(wiseSaying)
		return createNumber
	}

	fun getList(): List<WiseSaying> {
		return wiseSayings.toList()
	}

	fun findById(id: Int): WiseSaying? {
		return wiseSayings.find { it.id == id }
	}

	fun delete(wiseSaying: WiseSaying) {
		wiseSayings.remove(wiseSaying)
	}
}
