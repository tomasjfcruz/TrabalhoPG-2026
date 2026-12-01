//Ficheiro com as função para desenhar todos os elementos do jogo no Canvas
import pt.isel.canvas.*

const val MESSAGE_X_POS = 80
const val MESSAGE_Y_POS = 12
const val FONT_SIZE = 32

//Função que escreve a frase de "Game over" quando se perde o jogo
fun Canvas.drawGameMessage(g:Game) {
    val x = width / 2 - MESSAGE_X_POS
    val y = height - MESSAGE_Y_POS
    val txtOver = "Game Over"
    val txtWin = "You Win!"
    val fontSize = FONT_SIZE
    if (g.over) drawText(x, y, txtOver,RED, fontSize)
    if(g.win) drawText(x, y, txtWin,GREEN, fontSize)
}

//Função que desenha os elementos no Canvas
fun Canvas.drawGame(g: Game) {
    erase()
    drawShip(g.ship)   //desenhar a nave
    g.invaders.list.forEach { drawAlien(it) }
    g.ship.shots.forEach { drawShot (it) } //desenhar os tiros da nave
    g.alienShots.forEach { drawShot (it) } //desenhar os tiros dos aliens
    if (g.over || g.win) drawGameMessage(g) //se a condição de o jogo acabar ou ganhar é ativada, escreve a frase "Game over" ou "You Win!" na tela
}