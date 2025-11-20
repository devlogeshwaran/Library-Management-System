function showBooks(){
    
    fetch("http://localhost:8080/books")//Api end point
    .then((response)=>response.json())
    .then((books)=>{
        const dataTable=document.getElementById("booktable")

        books.forEach(book => {
            var row =`<tr>
            <td>${book.bookId}</td>
            <td>${book.bookName}</td>
            <td>${book.author}</td>
            <td>${book.checkoutInWeeks}</td>
            </tr>`
            
            dataTable.innerHTML+=row;
        });
    })
}

function showEnrolledStudents(){

    fetch("http://localhost:8080/books/enrolled")//Api end point
    .then((response)=>response.json())//http response into json object
    .then((students)=>{
        const dataTable=document.getElementById("enrolledtable")

        students.forEach(student => {
            var row =`<tr>
            <td>${student.name}</td>            
            <td>${student.emailId}</td>            
            <td>${student.bookName}</td>            

            </tr>`
            
            dataTable.innerHTML+=row;
        });
    })

}