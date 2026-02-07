async function load(){
  var token = sessionStorage.getItem('token')

  if(!token){
    console.log("erro")       // funcão com tentativa de redirecionar para a pagina de login ao carregar se não tiver token
    window.location.href = "http://localhost:4242/pages/login.html";
  }

}

document.getElementById("principal-products").addEventListener("click", function(event) { // nesse evento pega o elemento clicado e gera a página do produto
  if (event.target.classList.contains("button")) {
    const product = event.target.closest(".prd");
    const name = product.querySelector("h3").textContent;
    const price = product.querySelector("p").textContent
    const image = product.querySelector("img").src;
    const id = product.dataset.id

    console.log("Produto selecionado:", name);
    console.log("Imagem:", image);

    // Salva no localStorage para ser acessado na próxima página
    localStorage.setItem("selectedProductName", name);
    localStorage.setItem("selectedProductImage", image);
    localStorage.setItem("selectedProductPrice", price);
    localStorage.setItem("selectedProductId", id);

    // Redireciona para a página de produto
    window.location.href = "/produto";
  }
});


  async function changeImage(image) {
    const productSelected = document.getElementById("container-product");

    if (!productSelected) {
      console.error("⚠️ Elemento #container-product não encontrado!");
      return;
    }

    productSelected.querySelector("img").src = image;
  }



  async function loadPrincipalProducts() {
    const response = await fetch('/products', {

      method: 'GET',
      headers: {
      'Content-Type': 'application/json',
      'Accept': 'application/json'
      }

    });

  // pega o retorno da response e transforma em um json
  const data = await response.json();


  const elements = document.getElementsByClassName("prd");
  Array.from(elements).forEach(function(element, index) {

    const name = element.querySelector("h3").innerText = data[index].name;
    const price = element.querySelector("p").innerText = "R$: " + data[index].price;
    element.dataset.id = data[index].id;
    console.log([element.dataset.id])
    const img = element.querySelector("img");

    });
  }

  loadPrincipalProducts();
