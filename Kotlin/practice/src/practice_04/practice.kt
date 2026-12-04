
class Book(var title: String, var author: String, var page: Int, var isRead: Boolean) {

    fun markIsRead(){
       isRead = true
    }

    fun info(): String{
        var inf: String = "Title: \"$title\" - $author, $page str. - "
        if(isRead)
        {
            inf + "прочитано"
        }
        else inf + "не прочитано"
        return inf
    }

}



fun main(){

    var book = Book("Маргарита и Маргарита", "ДимаКД", 800, false)
    book.markIsRead()
    println(book.info())

}