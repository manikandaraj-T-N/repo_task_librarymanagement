// Load "file text" from localStorage
function loadFile() {
    return localStorage.getItem("libraryFile") || "";
}

// Save back to "file"
function saveFile(content) {
    localStorage.setItem("libraryFile", content);
}

// Convert file text → array of objects
function getBooks() {
    const file = loadFile().trim();
    if (file === "") return [];
    
    return file.split("\n").map(line => {
        const [title, author, status] = line.split(",");
        return { title, author, status };
    });
}

// Convert array → text and save
function saveBooks(list) {
    let text = list.map(b => `${b.title},${b.author},${b.status}`).join("\n");
    saveFile(text);
}

// Add a new book
function addBook() {
    let title = document.getElementById("title").value.trim();
    let author = document.getElementById("author").value.trim();

    if (!title || !author) {
        alert("All fields required!");
        return;
    }

    let books = getBooks();

    // Prevent duplicate titles
    if (books.some(b => b.title.toLowerCase() === title.toLowerCase())) {
        alert("Book already exists!");
        return;
    }

    books.push({ title, author, status: "available" });
    saveBooks(books);

    document.getElementById("title").value = "";
    document.getElementById("author").value = "";

    renderBooks();
}

// Borrow a book
function borrowBook(title) {
    let books = getBooks();

    books = books.map(b => {
        if (b.title === title && b.status === "available") {
            b.status = "borrowed";
        }
        return b;
    });

    saveBooks(books);
    renderBooks();
}

// Return a book
function returnBook(title) {
    let books = getBooks();

    books = books.map(b => {
        if (b.title === title && b.status === "borrowed") {
            b.status = "available";
        }
        return b;
    });

    saveBooks(books);
    renderBooks();
}

// Render lists
function renderBooks() {
    const search = document.getElementById("search").value.toLowerCase();

    const availableList = document.getElementById("availableList");
    const borrowedList = document.getElementById("borrowedList");

    availableList.innerHTML = "";
    borrowedList.innerHTML = "";

    const books = getBooks();

    books
        .filter(b => b.title.toLowerCase().includes(search))
        .forEach(book => {
            let li = document.createElement("li");
            li.innerHTML = `
                <strong>${book.title}</strong> by ${book.author}
                ${book.status === "available"
                    ? `<button style="float:right" onclick="borrowBook('${book.title}')">Borrow</button>`
                    : `<button style="float:right" onclick="returnBook('${book.title}')">Return</button>`}
            `;

            if (book.status === "available") availableList.appendChild(li);
            else borrowedList.appendChild(li);
        });
}

// Initialize page
renderBooks();
