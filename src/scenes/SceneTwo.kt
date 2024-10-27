package scenes

import com.gameEngineLib.Scene
import objects.ObjOne
import java.awt.Color

class SceneTwo() : Scene(name = "SceneTwo") {
    override fun onInit() {
        var obj = ObjOne("o3", 10, 10, 10, 10, Color.BLUE)
        obj.enable()
        addObject(obj)

        var obj2 = ObjOne("o4", 20, 20, 10, 10, Color.PINK)
        obj2.enable()
        addObject(obj2)
    }
}