const box = document.querySelector(".pulse");

box.addEventListener("animationend", function() {
    window.location.href = "dashboard.html";  // change page here
});

function Enter()
{
  const btn = document.getElementById("enter-btn");
  const amt = document.getElementById("withdrawAmt").value;
  const inputs = document.querySelectorAll('.otp-field');
  if((amt % 10) == 0 && amt!=null)
  {
    
      document.querySelector(".pass").classList.toggle('hidden');
      document.querySelector(".pass").classList.toggle('fade');
  
    // Auto-focus first input on load
        window.onload = () => inputs[0].focus();

        // 1. Handle Input Logic (Focus next, backspace, paste)
        inputs.forEach((input, index) => {
            // Handle typing (move to next)
            input.addEventListener('input', (e) => {
                const value = e.target.value;

                // Only allow numbers
                if (!/^\d+$/.test(value)) {
                    e.target.value = '';
                    return;
                }

                if (value.length === 1 && index < inputs.length - 1) {
                    inputs[index + 1].focus();
                }
            });

            // Handle Backspace (move to previous)
            input.addEventListener('keydown', (e) => {
                if (e.key === 'Backspace' && !e.target.value && index > 0) {
                    inputs[index - 1].focus();
                }
                
                // Allow submitting with "Enter" key on the last input
                if (e.key === 'Enter' && index === inputs.length - 1) {
                    btn.click();
                }
            });
            
        });

        setTimeout(() => {
          document.querySelector(".pass").classList.toggle('hidden');
          document.querySelector(".pass").classList.toggle('fade');
        }, 15000);
  }
  else{
    alert("Please Enter Proper Amount!");
  }
}





function send(data, callback){
console.log(data.get("action"));
 fetch("atm",{
  method:"POST",
  body:data
 })
 .then(r=>r.text())
 .then(d=>callback(d));
}

/* LOGIN */
function login(){
console.log("log in");
 let fd = new URLSearchParams();
 fd.append("action","login");
 fd.append("account",document.getElementById("ac").value);
 fd.append("pin",document.getElementById("pin").value);

 send(fd,function(res){

  if(res=="success")
   location="loading.html";
  else
   alert(res);
 });
}


// set pin (insert new data)
function setPin()
{
  let type;
  if(document.getElementById("type").value == 1)
  {
    type = 'saving';
  }
  else if(document.getElementById("type").value == 2)
  {
    type = 'current'
  }
  else{
    type = null;
  }

  if(document.getElementById("newPin").value == document.getElementById("confirmPin").value){
  let fd = new URLSearchParams();
  fd.append("action", "setPin");
  fd.append("account", document.getElementById("ac").value);
  fd.append("pin", document.getElementById("pin").value);
  fd.append("newpin", document.getElementById("newPin").value);
  fd.append("type", type);

  send(fd, alert);
  setTimeout(() => {
    window.location.href = "account.html";
  }, 2000);
  }
  else{
    alert("your new pin and confirm pin is not same or you can't enter currect type of account");
  }
}

/* DEPOSIT */
function deposit(){

 let fd = new URLSearchParams();
 fd.append("action","deposit");
 fd.append("amount",document.getElementById("depositAmt").value);

 send(fd,alert);
}

function check()
{
  const inputs = document.querySelectorAll('.otp-field');
  let pin = '';
  inputs.forEach(input => pin += input.value);
  console.log(pin);

  console.log("pin");
 let fd = new URLSearchParams();
 fd.append("action","pin");
 fd.append("pin",pin);

 send(fd,function(res){

  if(res=="success")
   withdraw();
  else
   alert(res);
 });
}

/* WITHDRAW */
function withdraw(){

 let fd = new URLSearchParams();
 fd.append("action","withdraw");
 fd.append("amount",document.getElementById("withdrawAmt").value);

 send(fd,alert);
}

/* MINI */
function toggleMini(){

 let box = document.getElementById("miniBox");

 if(box.style.display=="block"){
  box.style.display="none";
  return;
 }

 box.style.display="block";
 loadMini();
}

/* Load Mini Statement */
function loadMini(){

 let fd = new URLSearchParams();
 fd.append("action","mini");

 send(fd,function(data){
   console.log("Mini Data:", data);
   document.getElementById("miniData").innerHTML = data;
 });

 setTimeout(() => {
  let box = document.getElementById("miniBox");
  box.style.display="none";
 }, 10000);
}

// check balance
function bal(){
console.log("balance");
 let fd = new URLSearchParams();
 fd.append("action","balance");

 send(fd,function(data){
   console.log("Balance:", data);
   document.getElementById("check").innerHTML = data;
 });

 setTimeout(() => {
  document.getElementById("check").innerHTML = null;
 }, 10000);
}

/* LOGOUT */
function logout(){

 let fd = new URLSearchParams();
 fd.append("action","logout");

 document.getElementById("exit").innerHTML =
 "<div class='loader-box'><div class='text-loader'>Exiting</div></div>";

 send(fd,function(res){

   if(res.trim() === "logout"){

      setTimeout(function(){
         window.location.href="welcome.html";
      },3000);

   } else {
      alert("Logout Failed");
   }

 });
}
