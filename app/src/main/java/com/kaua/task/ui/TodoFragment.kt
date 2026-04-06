package com.kaua.task.ui

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.kaua.task.R
import com.kaua.task.data.model.Task
import com.kaua.task.databinding.FragmentTodoBinding
import com.kaua.task.ui.adapter.TaskAdapter

class TodoFragment : Fragment() {

        private var _binding: FragmentTodoBinding? = null
    private  val binding get() = _binding!!

    private lateinit var taskAdapter: TaskAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentTodoBinding.inflate(inflater, container,false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        initListeners()

        initRecyclerView(getTask())
    }

    private fun initListeners(){
        binding.floatingActionButton.setOnClickListener { findNavController().navigate((R.id.action_homeFragment_to_formTaskFragment)) }
    }

    private fun initRecyclerView(taskList: List<Task>){

        taskAdapter = TaskAdapter(taskList)
        binding.recyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerView.setHasFixedSize(true)

        binding.recyclerView.adapter = taskAdapter

    }

    private fun getTask() = listOf(
        Task("0", "Criar nova tela do app"),
        Task("1","Validar informacoes"),
        Task("2","Salvar token localmente")
        )


    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}