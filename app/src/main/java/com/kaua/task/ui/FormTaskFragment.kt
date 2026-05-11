package com.kaua.task.ui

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
import com.google.firebase.auth.ktx.auth
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.ktx.database
import com.google.firebase.ktx.Firebase
import com.kaua.task.R
import com.kaua.task.data.model.Status
import com.kaua.task.data.model.Task
import com.kaua.task.databinding.FragmentFormTaskBinding
import com.kaua.task.util.initToolbar
import com.kaua.task.util.showBottomSheet

class FormTaskFragment : Fragment() {
    private var _binding: FragmentFormTaskBinding? = null
    private  val binding get() = _binding!!

    private lateinit var task : Task

    private var newTask: Boolean = true

    private var status : Status = Status.TODO

    private lateinit var reference : DatabaseReference

    private lateinit var auth : FirebaseAuth

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFormTaskBinding.inflate(inflater,container,false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)


        reference = Firebase.database.reference
        auth = Firebase.auth

        initToolbar(binding.toolbar)
        initListener()
    }

    private fun initListener() {
        binding.buttonSave.setOnClickListener {
            validateData()
        }

        binding.radioGroup.setOnCheckedChangeListener { _, id ->
            status = when (id) {
                R.id.rbTodo -> Status.TODO
                R.id.rbDoing -> Status.DOING
                else -> Status.DONE
            }
        }

    }

    private fun validateData(){
        val description = binding.editTextDescricao.text.toString().trim()

        if (description.isNotBlank()) {
            if (newTask) task = Task(
                reference.database.reference.push().key ?: "",
                description,
                status
            )
            saveTask()
        } else {
            showBottomSheet(message = getString(R.string.description_empty))
        }
    }

    private fun saveTask () {
        binding.progressBar.isVisible = true
        reference
            .child("task")
            .child(auth.currentUser?.uid ?: "")
            .child(task.id)
            .setValue(task).addOnCompleteListener { result ->
                if (result.isSuccessful) {
                    showBottomSheet(message = getString(R.string.text_save_success_form_task_fragment))



                    if (newTask) {
                        findNavController().popBackStack()
                    } else {
                        binding.progressBar.isGone = true
                    }
                } else {
                    binding.progressBar.isGone = true
                    showBottomSheet(message = getString(R.string.text_error_generic))
                }
            }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }


}