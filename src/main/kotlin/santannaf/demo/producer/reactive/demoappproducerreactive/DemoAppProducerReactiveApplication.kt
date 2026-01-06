package santannaf.demo.producer.reactive.demoappproducerreactive

import com.tanna.annotation.EnabledArchKafka
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import reactor.core.publisher.Hooks

@SpringBootApplication(scanBasePackages = ["com", "santannaf"])
@EnabledArchKafka(appName = "demo-app-producer-reactive")
class DemoAppProducerReactiveApplication

fun main(args: Array<String>) {
    Hooks.enableAutomaticContextPropagation()
    runApplication<DemoAppProducerReactiveApplication>(*args)
}
