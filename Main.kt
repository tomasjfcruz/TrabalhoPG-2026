//O Ficheiro que contém a função main
import pt.isel.canvas.*

fun main() {
    onStart {
        val area = Area(WIDTH, HEIGHT)
        val arena = Canvas(area.width, area.height, BLACK)
        var game = Game(
            area = area,
            alienShots = emptyList(),
            ship = SpaceShip(name = "spaceship", pos = Position(arena.width / 2, SHIP_POS_Y), width = SHIP_WIDTH, height = SHIP_HEIGHT, shots = emptyList()),
            invaders = createInvaders(),
            points = 0,
            over = false,
            win = false)
        arena.onMouseDown {
            game = game.fire()
        }
        arena.onKeyPressed { ke ->
            if (ke.char == ' ')  //Disparar só quando clicar na barra de espaço
                game = game.fire()
        }
        arena.onMouseMove { me ->
            game = game.moveShip(me.x)
        }
        arena.onTimeProgress(ALIEN_MOVE_INTERVAL) {
            game = game.alienFire()
            game = game.alienMove()
        }
        arena.onTimeProgress(FRAME_TIME) {
            game = game.loop()
            arena.drawGame(game)
        }
    }
    onFinish { }
}