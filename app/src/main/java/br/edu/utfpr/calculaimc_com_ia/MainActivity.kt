package br.edu.utfpr.calculaimc_com_ia

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import br.edu.utfpr.calculaimc_com_ia.databinding.ActivityMainBinding
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.buttonCalcular.setOnClickListener {
            calcularEExibirIMC()
        }

    } //fim do onCreate

    private fun calcularEExibirIMC() {
        // 1. Limpar erros de validação anteriores (boa prática)
        binding.textFieldPesoLayout.error = null
        binding.textFieldAlturaLayout.error = null
        binding.textViewResultado.text = "" // Limpa resultado anterior

        // 2. Obter os valores dos EditTexts como String
        val pesoStr = binding.editTextPeso.text.toString()
        val alturaStr = binding.editTextAltura.text.toString()

        // 3. Validar se os campos estão preenchidos
        if (pesoStr.isBlank()) {
            binding.textFieldPesoLayout.error = "Peso não pode estar vazio"
            // Opcional: Toast.makeText(this, "Por favor, insira o peso.", Toast.LENGTH_SHORT).show()
            return // Interrompe a função se o peso estiver vazio
        }

        if (alturaStr.isBlank()) {
            binding.textFieldAlturaLayout.error = "Altura não pode estar vazia"
            // Opcional: Toast.makeText(this, "Por favor, insira a altura.", Toast.LENGTH_SHORT).show()
            return // Interrompe a função se a altura estiver vazia
        }

        try {
            // 4. Converter as strings para Double
            val peso = pesoStr.toDouble()
            val altura = alturaStr.toDouble()

            // 5. Validar se os valores são positivos
            if (peso <= 0) {
                binding.textFieldPesoLayout.error = "Peso deve ser maior que zero"
                return
            }
            if (altura <= 0) {
                binding.textFieldAlturaLayout.error = "Altura deve ser maior que zero"
                return
            }
            // Opcional: Adicionar validação de limite superior para altura, ex: altura < 3.0 (metros)

            // 6. Calcular o IMC
            // Fórmula: IMC = peso (kg) / (altura (m) * altura (m))
            val imc = peso / (altura * altura)

            // 7. Formatar o resultado do IMC para duas casas decimais
            // Usar Locale.getDefault() para usar o separador decimal do sistema do usuário (',' ou '.')
            // Se quiser forçar o ponto como separador, use Locale.US
            val imcFormatado = String.format(Locale.getDefault(), "%.2f", imc)

            // 8. Determinar a classificação do IMC (exemplo básico)
            val classificacao = when {
                imc < 18.5 -> "Abaixo do peso"
                imc < 24.9 -> "Peso normal"
                imc < 29.9 -> "Sobrepeso"
                imc < 34.9 -> "Obesidade Grau I"
                imc < 39.9 -> "Obesidade Grau II"
                else -> "Obesidade Grau III (Mórbida)"
            }

            // 9. Exibir o resultado no TextView
            val resultadoCompleto = "Seu IMC é: $imcFormatado\nClassificação: $classificacao"
            binding.textViewResultado.text = resultadoCompleto

        } catch (e: NumberFormatException) {
            // Tratar o erro caso a conversão para Double falhe (ex: usuário digitou texto)
            binding.textViewResultado.text = "Valores inválidos."
            Toast.makeText(this, "Por favor, insira números válidos para peso e altura.", Toast.LENGTH_LONG).show()
            // Você pode definir erros nos TextFields também, se desejar
            if (!isValidNumber(pesoStr)) binding.textFieldPesoLayout.error = "Valor inválido"
            if (!isValidNumber(alturaStr)) binding.textFieldAlturaLayout.error = "Valor inválido"
        }
    }

    // Função auxiliar para verificar se uma string pode ser convertida para Double (opcional)
    private fun isValidNumber(s: String): Boolean {
        return try {
            s.toDouble()
            true
        } catch (e: NumberFormatException) {
            false
        }
    }

}










