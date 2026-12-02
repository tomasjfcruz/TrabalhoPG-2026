//Ficheiro com as função para desenhar todos os elementos do jogo no Canvas
import pt.isel.canvas.*

const val MESSAGE_HALF_WIDTH = 80
const val MESSAGE_Y_POS = 12
const val SCORE_X_POS = 10
const val SCORE_Y_POS = HEIGHT - MESSAGE_Y_POS //488
const val FONT_SIZE = 32

//Função que escreve a frase de "Game over" ou "You Win!" quando se perde o jogo
fun Canvas.drawGameMessage(g: Game) {
    val x = width / 2 - MESSAGE_HALF_WIDTH
    val y = height - MESSAGE_Y_POS
    val txtOver = "Game Over"
    val txtWin = "You Win!"
    if (g.over) drawText(x, y, txtOver,RED, FONT_SIZE)
    if(g.win) drawText(x, y, txtWin,GREEN, FONT_SIZE)
}

//Desenha a pontuação no canto inferior da tela
fun Canvas.drawScore(g: Game) {
    val x = SCORE_X_POS
    val y = SCORE_Y_POS
    val txt = g.points.toString()   //OU "${g.points}" ; a pontuação é a pontuação corrente do jogo
    drawText(x, y, txt, WHITE, FONT_SIZE)
}

//Função que desenha os elementos no Canvas
fun Canvas.drawGame(g: Game) {
    erase()
    drawShip(g.ship)   //desenhar a nave
    g.invaders.list.forEach { drawAlien(it) }
    g.ship.shots.forEach { drawShot (it) } //Desenhar os tiros da nave
    g.alienShots.forEach { drawShot (it) } //Desenhar os tiros dos aliens
    drawScore(g)
    if (g.over || g.win) drawGameMessage(g) //Se a condição de o jogo acabar ou ganhar é ativada, escreve a frase "Game over" ou "You Win!" na tela
}