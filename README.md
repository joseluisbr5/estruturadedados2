# 🧠 Estruturas de Dados em Java  
**Trabalho de Composição da 2ª Nota — Estrutura de Dados**  
👨‍🎓 *Aluno:* José Luis Meneses da Silva  
🏫 *Curso:* Engenharia de Software – Centro Universitário Santo Agostinho  

---

## 🎯 Objetivo  
Implementar **três tipos de listas encadeadas** em Java, aplicando os conceitos de **nós** e **ponteiros (referências)**.  
As estruturas desenvolvidas foram:  
- Lista Encadeada **Simples**  
- Lista **Duplamente Encadeada**  
- Lista **Circular**  

Cada estrutura implementa as quatro operações obrigatórias: **inserção**, **busca**, **remoção** e **listagem**.  

---

## 📘 Explicação das Estruturas  

### 🔹 Lista Encadeada Simples  
- Cada nó armazena um valor e aponta apenas para o **próximo**.  
- Percorre os elementos em **um único sentido (início → fim)**.  
- Estrutura mais simples e leve.  

**Exemplo de saída:**  
```
10 20 30
Buscar 20: true
Remover 20...
10 30
```

---

### 🔹 Lista Duplamente Encadeada  
- Cada nó possui referências para o **nó anterior** e para o **próximo**.  
- Permite percorrer a lista **nos dois sentidos**.  
- Ideal para navegação e remoção eficientes.  

**Exemplo de saída:**  
```
Listagem normal: 10 20 30
Listagem reversa: 30 20 10
Após remover 20: 10 30
```

---

### 🔹 Lista Encadeada Circular  
- O **último nó aponta de volta para o primeiro**, formando um **ciclo**.  
- Permite percorrer a lista de forma contínua.  
- Muito usada em filas circulares e sistemas cíclicos.  

**Exemplo de saída:**  
```
5 10 15
Buscar 10: true
Após remover 10: 5 15
```

---

## ⚙️ Instruções de Execução  

### ▶️ Lista Simples  
```bash
cd ListaSimples
javac *.java
java Main
```

### ▶️ Lista Dupla  
```bash
cd ListaDupla
javac *.java
java Main
```

### ▶️ Lista Circular  
```bash
cd ListaCircular
javac *.java
java Main
```

> 💡 É necessário ter o **JDK 17 ou superior** instalado.  

---

## 🧩 Estrutura do Projeto  
```
EstruturasDeDados/
 ├── ListaSimples/
 │   ├── Node.java
 │   ├── ListaSimples.java
 │   └── Main.java
 ├── ListaDupla/
 │   ├── Node.java
 │   ├── ListaDupla.java
 │   └── Main.java
 ├── ListaCircular/
 │   ├── Node.java
 │   ├── ListaCircular.java
 │   └── Main.java
 └── README.md
```

---

## 🧪 Exemplos de Uso e Saídas  

### 🟢 Lista Simples  
```
10 20 30
Buscar 20: true
Remover 20...
10 30
```

### 🔵 Lista Dupla  
```
Listagem normal: 10 20 30
Listagem reversa: 30 20 10
Após remover 20: 10 30
```

### 🟠 Lista Circular  
```
5 10 15
Buscar 10: true
Após remover 10: 5 15
```

---


---

✍️ **Autor:** José Luis Meneses da Silva  
🎓 **Curso:** Engenharia de Software  
🏫 **Instituição:** Centro Universitário Santo Agostinho  
📅 **Ano:** 2025  
