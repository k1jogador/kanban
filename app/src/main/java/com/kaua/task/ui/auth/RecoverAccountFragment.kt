package com.kaua.task.ui.auth

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.view.isGone
import androidx.core.view.isVisible
import com.google.firebase.auth.FirebaseAuth
import com.kaua.task.R
import com.kaua.task.databinding.FragmentRecoverAccountBinding
import com.kaua.task.util.initToolbar
import com.kaua.task.util.showBottomSheet

class RecoverAccountFragment : Fragment() {
    private var _binding: FragmentRecoverAccountBinding? = null
    private  val binding get() = _binding!!

    private lateinit var auth: FirebaseAuth

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentRecoverAccountBinding.inflate(inflater, container,false)
        return binding.root


    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        auth = FirebaseAuth.getInstance()

        initToolbar(binding.toolbar)
        initListener()
    }

    private fun initListener() {
        binding.button.setOnClickListener { validateData() }
    }

    private fun validateData(){
        val email = binding.email.text.toString().trim()

        if ( email.isNotBlank() ) {
            recoverAccountUser(email)

        } else {
            showBottomSheet(message = getString(R.string.email_empty))
        }

    }

    private fun recoverAccountUser(email: String) {
        binding.progessBar.isVisible = true
        try {
            auth.sendPasswordResetEmail(email)
                .addOnCompleteListener { task ->
                    binding.progessBar.isGone = true
                    if (task.isSuccessful){
                        showBottomSheet(message = getString(R.string.text_message_sent_email_reset_password))
                    } else {
                        showBottomSheet(message = task.exception?.message.toString())
                    }
                }
        } catch (e: Exception) {
            binding.progessBar.isGone = true
            showBottomSheet(message = e.message.toString())
        }
    }


    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }

}