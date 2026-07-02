
  // Import the functions you need from the SDKs you need
  import { initializeApp } from "https://www.gstatic.com/firebasejs/12.15.0/firebase-app.js";
  import { getAuth , 
    createUserWithEmailAndPassword,
    signInWithEmailAndPassword,
    GoogleAuthProvider,
    signInWithPopup
   } 
  from "https://www.gstatic.com/firebasejs/12.15.0/firebase-auth.js";
  const firebaseConfig = {
    apiKey: "AIzaSyBdY2t5v-oWRx42aE4_eBG9iw7IM9AP0-o",
    authDomain: "dialogin-d781e.firebaseapp.com",
    projectId: "dialogin-d781e",
    storageBucket: "dialogin-d781e.firebasestorage.app",
    messagingSenderId: "279545325631",
    appId: "1:279545325631:web:0dfb9ff70990a663edb08a",
    measurementId: "G-F56PC9FW28"
  };

  // Initialize Firebase
  const app = initializeApp(firebaseConfig);
  const auth = getAuth(app);
  
// change the Nmae of the function and btn when coding html
// html sign up for new user

let sbtn = document.getElementById("btn1");
if(sbtn){
sbtn.addEventListener("click",()=>{


    let email = document.getElementById("SignUpEmail").value;
    let password= document.getElementById("SPassword").value

createUserWithEmailAndPassword(auth, email, password)
  .then((userCredential) => {
    // Signed up 
    const user = userCredential.user;
    console.log(user.email)
    window.location.href="../About.html"

    // replace the ref with the actual name of the log in html file 
  })
  .catch((error) => {
    //const errorCode = error.code;
    //const errorMessage = error.message;
    console.log(error.message);
    alert(error.message);
    if (error.code === "auth/email-already-in-use") {
        alert("An account with this email already exists. Please log in instead.");
    } else if (error.code === "auth/weak-password") {
        alert("Password must be at least 6 characters.");
    } else if (error.code === "auth/invalid-email") {
        alert("Please enter a valid email address.");
    } else {
        alert(error.message);
    }
});

  if (!email || !password) {
    alert("Please fill in all fields");
    return;
}
if (password.length < 6) {
    alert("Password must be at least 6 characters");
    return;
}

})

  //Google GoogleAuthProvider Sign Up section
  const provider = new GoogleAuthProvider();
  let gbtn = document.getElementById("googleBtn");
  if (gbtn) {
      gbtn.addEventListener("click", () => {
          signInWithPopup(auth, provider)
              .then((result) => {
                  const user = result.user;
                  console.log(user.email);
                  window.location.href = "About.html";
              })
              .catch((error) => {
                  console.log(error.message);
              });
      });
  }
}


// log in existing user
// please change the name when coding html

let lbtn = document.getElementById("btn2");
 if (lbtn)
{
  lbtn.addEventListener("click",()=>{

  let email = document.getElementById("LogInEmail").value;
  let password= document.getElementById("LPassword").value

  signInWithEmailAndPassword(auth, email, password)
    .then((userCredential) => {
      // Signed in  
      const user = userCredential.user;
      console.log(user.email)
      alert("Log in Successfull")
      window.location.href ="../dashboard.html"

  // change this ref to the home screen after loading 

  })
  .catch((error) => {
    const errorCode = error.code;
    const errorMessage = error.message;
    console.log(errorMessage)
  });

  })

  //Google GoogleAuthProvider login section

  const provider = new GoogleAuthProvider();
  let gbtn = document.getElementById("googleBtn");
  if (gbtn) {
      gbtn.addEventListener("click", () => {
          signInWithPopup(auth, provider)
              .then((result) => {
                  const user = result.user;
                  console.log(user.email);
                  window.location.href = "dashboard.html";
              })
              .catch((error) => {
                  console.log(error.message);
              });
      });
  }
}
 


