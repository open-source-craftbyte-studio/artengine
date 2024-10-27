package scenes

import com.gameEngineLib.Scene
import com.gameEngineLib.sceneManager
import objects.ObjOne
import java.awt.Color

class SceneOne() : Scene("SceneOne", true, true) {
    override fun onInit() {
        var obj = ObjOne("o1", 0, 0, 10, 10, Color.RED)
        obj.enable()
        addObject(obj)

        try {
            var x = sceneManager?.getSceneByName("SceneTwo")
            x?.renderCamera()
            x?.enable()
        } catch (e: Exception) {
            println(e)
        }
    }
}