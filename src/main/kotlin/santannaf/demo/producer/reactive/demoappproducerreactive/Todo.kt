package santannaf.demo.producer.reactive.demoappproducerreactive

import com.github.avrokotlin.avro4k.AvroName
import com.github.avrokotlin.avro4k.AvroNamespace
import kotlinx.serialization.Serializable

@Serializable
@AvroName("TodoV2")
@AvroNamespace("santannaf.demo.producer.reactive.demoappproducerreactive")
data class Todo(
    val id: Long,
    val code: String
)
