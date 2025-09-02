

document.addEventListener('htmx:afterRequest', function(event) {
    if(event.detail.target.id === "products-table-body") {
        console.log("Tabla actualizada con productos!");
    }
});


