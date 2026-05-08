package com.kaua.task.ui.auth

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.view.isGone
import androidx.core.view.isVisible
import androidx.navigation.fragment.findNavController
import com.google.firebase.auth.FirebaseAuth
import com.kaua.task.R
import com.kaua.task.databinding.FragmentRegisterBinding
import com.kaua.task.util.initToolbar
import com.kaua.task.util.showBottomSheet

class RegisterFragment : Fragment() {
    private var _binding: FragmentRegisterBinding? = null
    private  val binding get() = _binding!!

    private lateinit var auth: FirebaseAuth

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View{
        _binding = FragmentRegisterBinding.inflate(inflater, container,false)
        return binding.root


    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        initListener()
        initToolbar(binding.toolbar)
    }

    private fun initListener(){
        binding.button.setOnClickListener { validateData() }
    }

    private fun validateData(){
        val email = binding.email.text.toString().trim()
        val senha = binding.password.text.toString().trim()

        if ( email.isNotBlank() ) {
            if ( senha.isNotBlank() ){
                registerUser(email, senha)
            } else {
                showBottomSheet(message = getString(R.string.password_empty_register))
            }
        } else {
            showBottomSheet(message = getString(R.string.email_empty_register))
        }
    }


    private fun registerUser(email: String, password: String){
        binding.progressBar.isVisible = true
        try {
            val auth = FirebaseAuth.getInstance()

            auth.createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener { task ->
                    binding.progressBar.isGone = true
                    if (task.isSuccessful){
                        findNavController().navigate(R.id.action_global_homeFragment)
                    } else {

                        showBottomSheet(message = task.exception?.message.toString())
                    }
                }


        } catch (e: Exception) {
            binding.progressBar.isGone = true
            showBottomSheet(message = e.message.toString())
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }

}