package objects

import lib.types.GameObject
import java.awt.Color

class ObjTwo(
    name: String,
    x: Double,
    y: Double,
    width: Int,
    height: Int,
    color: Color = Color.RED
): GameObject(name, x, y,  width, height, color)