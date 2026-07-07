// Import the functions you need from the SDKs you need
import { initializeApp } from "https://www.gstatic.com/firebasejs/12.15.0/firebase-app.js";
import { getAuth , 
  createUserWithEmailAndPassword,
  signInWithEmailAndPassword,
  GoogleAuthProvider,
  signInWithPopup,
  sendEmailVerification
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

// Sign up new user
let sbtn = document.getElementById("btn1");
if(sbtn){
  sbtn.addEventListener("click",()=>{

    let email = document.getElementById("SignUpEmail").value;
    let password= document.getElementById("SPassword").value;

    if (!email || !password) {
      alert("Please fill in all fields");
      return;
    }
    if (password.length < 6) {
      alert("Password must be at least 6 characters");
      return;
    }

    createUserWithEmailAndPassword(auth, email, password)
      .then((userCredential) => {
        const user = userCredential.user;
        console.log(user.email);

        // Send verification email
        sendEmailVerification(user)
          .then(() => {
            alert("Verification email sent! Please check your inbox.");
          });

        // Do NOT redirect yet — wait until verified
      })
      .catch((error) => {
        console.log(error.message);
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
  });

  // Google Sign Up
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

// Log in existing user
let lbtn = document.getElementById("btn2");
if (lbtn){
  lbtn.addEventListener("click",()=>{

    let email = document.getElementById("LogInEmail").value;
    let password= document.getElementById("LPassword").value;

    signInWithEmailAndPassword(auth, email, password)
      .then((userCredential) => {
        const user = userCredential.user;

        // Check if email is verified
        if (user.emailVerified) {
          console.log(user.email);
          alert("Login successful!");
          window.location.href ="dashboard.html";
        } else {
          alert("Please verify your email before logging in.");
          auth.signOut();
        }
      })
      .catch((error) => {
        console.log(error.message);
        alert(error.message);
      });
  });

  // Google login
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
