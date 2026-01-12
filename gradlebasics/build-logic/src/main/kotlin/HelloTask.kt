import org.gradle.api.DefaultTask
import org.gradle.api.tasks.TaskAction

abstract class HelloTask() : DefaultTask() {
    @TaskAction
    fun execute() {
        doLast {
            print("Hello task: doLast")
        }
        print("Hello task: exec")
        doFirst {
            print("Hello task: doFirst")
        }
    }
}