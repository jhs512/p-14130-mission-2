import com.WiseSaying

class WiseSayingRepository {
	private var createNumber = 0
	private val wiseSayings = mutableListOf<WiseSaying>()

	fun save(content: String, writer: String): Int {
		val wiseSaying = WiseSaying(++createNumber, content, writer)
		wiseSayings.add(wiseSaying)
		return createNumber
	}

	fun getList(keyWordType: String?, keyWord: String?): List<WiseSaying> {
		if (keyWord == null) return wiseSayings

		val filterWiseSayings = wiseSayings.filter { if (keyWordType == "content") keyWord in it.content else keyWord in it.writer }

		return filterWiseSayings
	}

	fun findById(id: Int): WiseSaying? {
		return wiseSayings.find { it.id == id }
	}

	fun delete(wiseSaying: WiseSaying) {
		wiseSayings.remove(wiseSaying)
	}
}
