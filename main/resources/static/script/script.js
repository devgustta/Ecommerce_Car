// === EVENTO DO BOTÃO ===
document.getElementById('button').addEventListener('click', async function () {
  const email = document.getElementById('email').value.trim();
  const passwd = document.getElementById('passwd').value.trim();
  const sucesso = document.getElementById('sucesso');

  if (email === '' || passwd === '') {
    showError(sucesso, "Preencher todos os campos");
    return;
  }

  try {
    const statusCodeAndMsgError = await login(email, passwd);

    if (statusCodeAndMsgError.httpStatus === 401) {
      showError(sucesso, statusCodeAndMsgError.msg);
    }
    // Se for 200 ou 201, o redirecionamento já foi feito dentro do login()
  } catch (error) {
    showError(sucesso, "Erro na comunicação com o servidor");
    console.error(error);
  }
});



// === FUNÇÃO AUXILIAR PARA MOSTRAR ERRO ===
function showError(element, message) {
  element.innerText = message;
  element.style.backgroundColor = 'red';
  element.style.display = 'block';

  setTimeout(() => {
    element.style.display = 'none';
  }, 3000);
}



// === FUNÇÃO LOGIN COM ASYNC/AWAIT ===
async function login(email, password) {
  const response = await fetch('/login', {
    method: 'POST',
    headers: {
      'Content-Type': 'application/json',
      'Accept': 'application/json'
    },
    body: JSON.stringify({ email, password })
  });

  // pega o retorno da response e transforma em um json
  const data = await response.json();

  // Retorna o status imediatamente para o caller decidir o que fazer
  if (response.status >= 400) {
    // Tenta ler a mensagem de erro do backend
    let errorMessage = 'Falha no login';
    try {
      const errorData = await response.json();
      errorMessage = errorData.message || errorMessage;
    } catch {
      // Se não conseguir ler JSON, mantém mensagem genérica
    }
    
    console.error('Erro no login:', data.error); // pega a mensagem de erro devolvida pelo Back End
    return {msg: data.error, httpStatus: response.status}; // ← Retorna 401, 500, etc, e a mensagem de erro.
  }



  // Sucesso: 200 ou 201
  sessionStorage.setItem('token', data.token);
  console.log('Token salvo:', sessionStorage.getItem('token'));
  window.location.href = '/home';

  return response.status; // Opcional: retorna 200/201 se precisar
}