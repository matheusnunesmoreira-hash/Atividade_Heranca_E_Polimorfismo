/*
    Atividade - Herança e Polimorfismo
    Nome: Matheus Nunes Moreira
    RM: 570271
*/

/*
    Classes, atributos, e heranças foram baseados na
    modelagem de banco de dados, entidades e chaves em atividades prévias.
*/

package br.com.fiap.rm570271.view;

import br.com.fiap.rm570271.model.Despesa;
import br.com.fiap.rm570271.model.Receita;
import br.com.fiap.rm570271.model.Transacao;

import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {
        // Polimorfismo: referências da superclasse apontam para objetos das subclasses.
        Transacao primeiraTransacao = new Receita(
                1,
                1,
                1,
                5000.0,
                LocalDate.of(2026, 8, 5),
                "Recebimento de salário"
        );

        Transacao segundaTransacao = new Despesa(
                1,
                1,
                2,
                180.0,
                LocalDate.of(2026, 8, 6),
                "Conta de energia"
        );

        // Alteração de estado herdada de Transacao.
        primeiraTransacao.registrar();
        segundaTransacao.registrar();

        // A implementação sobrescrita é escolhida de acordo com o objeto concreto.
        double impactoReceita = primeiraTransacao.calcularImpactoNoSaldo();
        double impactoDespesa = segundaTransacao.calcularImpactoNoSaldo();
        double saldoSimulado = impactoReceita + impactoDespesa;

        System.out.println("=== Demonstração da Fintech ===");
        System.out.println(primeiraTransacao.gerarResumo());
        System.out.println(segundaTransacao.gerarResumo());
        System.out.println("Receita registrada: " + primeiraTransacao.isRegistrada());
        System.out.println("Despesa registrada: " + segundaTransacao.isRegistrada());
        System.out.println("Impacto da receita: " + impactoReceita);
        System.out.println("Impacto da despesa: " + impactoDespesa);
        System.out.println("Saldo simulado: " + saldoSimulado);
    }
}
