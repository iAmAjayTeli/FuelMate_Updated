package com.example.fuelmate.view.view.activities

import android.app.ProgressDialog
import android.content.Intent
import android.credentials.Credential
import android.os.Build
import android.os.Bundle
import android.view.WindowManager
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.DataBindingUtil
import com.example.fuelmate.R
import com.example.fuelmate.databinding.ActivitySignupBinding
import com.example.fuelmate.models.Users
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInAccount
import com.google.android.gms.auth.api.signin.GoogleSignInClient
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.google.android.gms.common.api.ApiException
import com.google.android.gms.tasks.OnCompleteListener
import com.google.android.gms.tasks.Task
import com.google.firebase.auth.AuthCredential
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.GoogleAuthProvider
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase
import java.util.Objects

class Signup : AppCompatActivity() {
    lateinit var mAuth: FirebaseAuth
    lateinit var mGoogleSignInClient: GoogleSignInClient
    lateinit var database: FirebaseDatabase
    private var RC_SIGN_IN:Int= 20

    lateinit var dialog: ProgressDialog
    lateinit var username: String
   lateinit var email: String
    lateinit var phoneNumber: String
    lateinit var password: String
    lateinit var RePassword: String
    lateinit var reference: DatabaseReference
    lateinit var binding: ActivitySignupBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DataBindingUtil.setContentView(this, R.layout.activity_signup)


        mAuth = FirebaseAuth.getInstance()
        database = FirebaseDatabase.getInstance()
        val gso = GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
            .requestIdToken(getString(R.string.default_web_client_id))
            .requestEmail()
            .build()

        mGoogleSignInClient = GoogleSignIn.getClient(this, gso)

        binding.ContinueWithGoogle.setOnClickListener {
              googleSignIn()
        }



        dialog = ProgressDialog(this@Signup)
        dialog.setTitle("Signup")
        dialog.setMessage("We're creating your Account")
        binding.Signup.setOnClickListener {
            username = binding.username.getText().toString()
            email = binding.email.getText().toString()
            phoneNumber = binding.PhoneNumber.getText().toString()
            password = binding.password.getText().toString()
            RePassword = binding.RePass.getText().toString()
            if (username.isNotEmpty() && email.isNotEmpty() && phoneNumber.isNotEmpty() && password.isNotEmpty() && RePassword.isNotEmpty()) {
                if (password == RePassword) {
                    mAuth.createUserWithEmailAndPassword(email, password)
                        .addOnCompleteListener(this@Signup) { task ->
                            if (task.isSuccessful) {
                                val user = mAuth.currentUser
                                if (user != null) {
                                    val userId = user.uid // Get the UID of the newly created user

                                    // Create a Users object with user details
                                    val users = Users(username, email, phoneNumber, password)

                                    // Store all user details under their UID
                                    val usersReference =
                                        FirebaseDatabase.getInstance().getReference("Users")
                                    usersReference.child(userId).setValue(users)

                                    // Continue with your success logic here
                                    Toast.makeText(
                                        this@Signup,
                                        "Account Created successfully",
                                        Toast.LENGTH_SHORT
                                    ).show()
                                    val intent = Intent(this@Signup, MainLogin::class.java)
                                    startActivity(intent)
                                    finish()
                                }
                            } else {
                                // If sign up fails, display an error message to the user.
                                val errorMessage =
                                    "Authentication failed: " + task.exception!!.message
                                Toast.makeText(this@Signup, errorMessage, Toast.LENGTH_SHORT).show()
                            }
                        }
                } else {
                    Toast.makeText(this@Signup, "Password is not matched", Toast.LENGTH_SHORT)
                        .show()
                }
            } else {
                Toast.makeText(this@Signup, "Fill all the details properly", Toast.LENGTH_SHORT)
                    .show()
            }
        }
        if (Build.VERSION.SDK_INT >= 21) {
            val window = this.window
            window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS)
            window.clearFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS)
            window.statusBarColor = getResources().getColor(R.color.grey)
        }
        binding.alreadyAc.setOnClickListener {
            val intent = Intent(this@Signup, MainLogin::class.java)
            startActivity(intent)
            finish()
        }
        binding.back.setOnClickListener {
            val intent = Intent(this@Signup, MainLogin::class.java)
            startActivity(intent)
            finish()
        }



    }

    private fun googleSignIn() {
        val intent= mGoogleSignInClient.signInIntent
        startActivityForResult(intent, RC_SIGN_IN)
    }

    @Deprecated("Deprecated in Java")
    override fun startActivityForResult(intent: Intent, requestCode: Int) {
        super.startActivityForResult(intent, requestCode)

        if(requestCode==RC_SIGN_IN){
            val task:Task<GoogleSignInAccount> = GoogleSignIn.getSignedInAccountFromIntent(intent)

            try{
                val account:GoogleSignInAccount= task.getResult(ApiException::class.java)
                firebaseAuth(account.idToken)
            }
            catch (e:Exception){
                Toast.makeText(this, "${e.message}", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun firebaseAuth(idToken: String?) {
        val credential = GoogleAuthProvider.getCredential(idToken, null)
        mAuth.signInWithCredential(credential)
            .addOnCompleteListener(this) { task ->
                if (task.isSuccessful) {
                    // Sign in success, update UI with the signed-in user's information
                    val user = mAuth.currentUser
                    if (user != null) {
                        val map = hashMapOf<String, Any>(
                            "id" to user.uid,
                            "ProfilePhoto" to (user.photoUrl?.toString() ?: ""),
                            "DisplayName" to (user.displayName ?: "")
                        )

                        database.getReference().child("Users").child(user.uid).setValue(map)

                        val intent = Intent(this@Signup, MainActivity::class.java)
                        startActivity(intent)
                        finish()
                    } else {
                        Toast.makeText(this, "User is null", Toast.LENGTH_SHORT).show()
                    }
                } else {
                    // If sign in fails, display a message to the user.
                    Toast.makeText(this, "Authentication failed.",
                        Toast.LENGTH_SHORT).show()
                }
            }
    }


    public override fun onStart() {
        super.onStart()
        // Check if user is signed in (non-null) and update UI accordingly.
        val currentUser = mAuth.currentUser
        currentUser?.reload()
    }
}