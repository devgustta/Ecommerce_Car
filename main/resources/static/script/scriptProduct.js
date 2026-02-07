document.addEventListener("DOMContentLoaded", function() {
  // pegando os itens salvos na sessão e salvando nas variaveis
  const name = localStorage.getItem("selectedProductName");
  const image = localStorage.getItem("selectedProductImage");
  const price = localStorage.getItem("selectedProductPrice");
  const id = localStorage.getItem("selectedProductId");

  if (name && image) {
    // pegando as variaveis e atribuindo-as aos elementos da pagina
    document.getElementById("ProductName").textContent = name;
    document.querySelector("#container-product img").src = image;
    document.querySelector("#container-product p").textContent = price;
    const infos = document.getElementById("infos");
    infos.dataset.id = id //armazenando o id do produto no html para pesquisas futuras ao banco de dados
    console.log(infos.dataset.id)
  } else {
    console.warn("Nenhum produto selecionado.");
  }
});

async function load(){
  var token = sessionStorage.getItem('token')

  if(!token){
    console.log("erro")       // funcão com tentativa de redirecionar para a pagina de login ao carregar se não tiver token
    window.location.href = "http://localhost:4242/pages/login.html";
  }

}


async function putOnCar(){ // funcao temporaria até eu fazer a funcao de salvar no carrinho e finalizarmos o pedido quando quisermos
  const price = document.getElementById("price").textContent;
  const name = document.getElementById("ProductName").textContent;
  const id = localStorage.getItem("selectedProductId")

  /*const product = {
    price: price,
    name: name
  }*/

  const token = sessionStorage.getItem('token');
  const response = await fetch(`/car/${id}`, {
    method: 'POST',
    headers: {
      'Content-Type': 'application/json',
      'Accept': 'application/json',
      'Authorization': `Bearer ${token}`
    },
   // body: JSON.stringify({ product})
  });

  // pega o retorno da response e transforma em um json
  const data = await response.json();
  generateOrder(data, token)
}

async function generateOrder(cart, token) {
  const id = cart.id;
  // passo o id do carrinho para o controller order buscar esse carrinho e os seus respectivos produtos e fazer a soma do valor total
  const response = await fetch(`/order/${id}`, {
    method: 'POST',
    headers: {
      'Content-Type': 'application/json',
      'Accept': 'application/json',
      'Authorization': `Bearer ${token}`
    }
  });

  const data = await response.json()
  console.log(data)

  buyWithStripe(data.id, token)
}

async function buyWithStripe(idOrder, token){
  const response = await fetch(`/api/checkout/checkout-session/${idOrder}`, {
    method: 'POST',
    headers: {
      'Content-Type': 'application/json',
      'Accept': 'application/json',
      'Authorization': `Bearer ${token}`
    }
  });

  const data = await response.json();

  const url = data.url

  window.location.href = url;

}

async function addComment(){ // funcao destinada ao envio dos comentários
}
