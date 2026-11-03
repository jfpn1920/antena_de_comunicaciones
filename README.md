<img width="100%" src="https://capsule-render.vercel.app/api?type=waving&color=0:ED8B00,100:ED8B00&height=260&section=header&text=Antena%20de%20comunicaciones&desc=Bienvenidos%20usuarios%20a%20mi%20proyecto&fontSize=43&fontColor=ffffff&descSize=18&fontAlignY=38&descAlignY=58&animation=fadeIn"/>

<p align="justify">Este proyecto, llamado <b>antena de comunicaciones</b>, fue desarrollado en <b>Java</b> como un ejercicio práctico para fortalecer la lógica de programación mediante la creación de un sistema de gestión de antenas desde la consola. El programa cuenta con un menú principal de seis opciones que permite <b>registrar, editar, listar, buscar y eliminar</b> antenas, además de finalizar la ejecución del sistema. Cada antena almacena información como el nombre, la ubicación, el tipo, la frecuencia de operación, la altura, la cobertura y el estado de funcionamiento, utilizando siete arreglos paralelos con una capacidad máxima de <b>10 registros durante la ejecución</b>. Durante su desarrollo se aplicaron conceptos fundamentales de programación, como variables, arreglos, estructuras condicionales, ciclos repetitivos y estructuras de selección, además de procesos para buscar, modificar, eliminar y organizar registros. Este proyecto permite poner en práctica los conocimientos adquiridos en Java y sirve como base para desarrollar sistemas de gestión más avanzados utilizando otros lenguajes y tecnologías.</p>

<h2 align="center">⚙️ Funcionamiento del menú principal</h2>

### ➕ Registrar antena

<p align="justify">La opción <b>1) registrar antena</b> permite almacenar una nueva antena en el sistema. Para comenzar, el programa genera un identificador mediante la variable <b>id</b>, utilizando la operación <b>total + 1</b>. Después, solicita el <b>nombre, ubicación, tipo de antena, frecuencia de operación en MHz, altura en metros, cobertura en kilómetros y estado de funcionamiento</b>. Los datos introducidos se almacenan en la posición correspondiente de sus respectivos arreglos: <b>nombres, ubicaciones, tipos, frecuencias, alturas, coberturas y estados</b>. Finalmente, muestra el mensaje de registro exitoso e incrementa la variable <b>total</b> en uno para actualizar la cantidad de antenas registradas. Los arreglos tienen una capacidad de 10 posiciones; sin embargo, el código actual no incluye una validación que impida registrar más de 10 antenas, por lo que intentar superar esa capacidad puede generar un error durante la ejecución.</p>

### ✏️ Editar antena

<p align="justify">La opción <b>2) editar antena</b> permite modificar la información de una antena registrada. Primero, el programa comprueba si existen registros mediante la condición <b>total == 0</b>. Si no hay antenas almacenadas, muestra el mensaje <b>"No existen antenas registradas."</b>. En caso contrario, presenta una lista con el identificador, nombre, ubicación, tipo, frecuencia, altura, cobertura y estado de cada antena. Después, solicita el identificador de la antena que se desea editar y comprueba que esté dentro del rango permitido mediante la condición <b>idBuscar &gt;= 1 && idBuscar &lt;= total</b>. Si la selección es válida, utiliza la operación <b>posicion = idBuscar - 1</b> para localizar el registro correspondiente y solicita nuevamente todos sus datos. La información introducida reemplaza los valores anteriores en los siete arreglos. Finalmente, muestra un mensaje indicando que la antena fue actualizada correctamente. Si el identificador no corresponde a un registro existente, presenta el mensaje <b>"ID no encontrada."</b>.</p>

### 📋 Listar antenas

<p align="justify">La opción <b>3) listar antenas</b> permite visualizar todas las antenas registradas actualmente en el sistema. Antes de mostrar la información, el programa comprueba si la variable <b>total</b> es igual a cero. Si no existen registros, presenta el mensaje <b>"No existen antenas registradas."</b>. Si hay antenas disponibles, utiliza un ciclo <b>for</b> para recorrer los arreglos desde la primera posición hasta la cantidad total de antenas almacenadas. Durante el recorrido, muestra el identificador y todos los datos de cada antena: <b>nombre, ubicación, tipo, frecuencia, altura, cobertura y estado</b>. Esta función facilita consultar los registros existentes sin necesidad de buscar cada antena individualmente.</p>

### 🔎 Buscar antena

<p align="justify">La opción <b>4) buscar antena</b> permite localizar una antena mediante su identificador. Primero, el programa comprueba si existen antenas registradas utilizando la condición <b>total == 0</b>. Si el sistema está vacío, muestra el mensaje <b>"No existen antenas registradas."</b>. En caso contrario, solicita el identificador de la antena que se desea buscar y verifica que esté dentro del rango válido mediante la condición <b>idBusqueda &gt;= 1 && idBusqueda &lt;= total</b>. Si el identificador es válido, utiliza la operación <b>posicion = idBusqueda - 1</b> para acceder a la posición correspondiente y muestra toda la información almacenada de esa antena. Si el identificador introducido no corresponde a ningún registro existente, presenta el mensaje <b>"ID no encontrada."</b>.</p>

### 🗑️ Eliminar antena

<p align="justify">La opción <b>5) eliminar antena</b> permite eliminar una antena registrada mediante su identificador. Antes de comenzar, el programa comprueba si existen registros almacenados. Si no hay antenas, muestra el mensaje <b>"No existen antenas registradas."</b>. Si hay registros disponibles, presenta una lista con la información de las antenas. Después, solicita el identificador de la antena que se desea eliminar y verifica que se encuentre dentro del rango permitido. Si el identificador es válido, utiliza la operación <b>posicion = idEliminar - 1</b> para localizar el registro. A continuación, emplea un ciclo <b>for</b> que comienza en la posición seleccionada y desplaza una posición hacia atrás los datos de las antenas posteriores en los siete arreglos: <b>nombres, ubicaciones, tipos, frecuencias, alturas, coberturas y estados</b>. Posteriormente, disminuye la variable <b>total</b> en uno y muestra el mensaje de eliminación exitosa. Si el identificador no corresponde a una antena registrada, presenta el mensaje <b>"ID no encontrada."</b>.</p>

### 🚪 Salir del menú principal

<p align="justify">La opción <b>6) salir</b> permite finalizar la ejecución del programa y muestra el mensaje <b>"Gracias por utilizar Antenas de Comunicaciones."</b>. El menú principal se encuentra dentro de una estructura repetitiva <b>do-while</b>, que mantiene el programa en funcionamiento mientras la opción seleccionada sea diferente de <b>6</b>. Cuando el usuario selecciona esta opción, la condición del ciclo deja de cumplirse y el programa finaliza su ejecución. Finalmente, se utiliza la instrucción <b>entrada.close()</b> para cerrar el objeto Scanner utilizado durante la lectura de datos.</p>

<h2 align="center">🧠 Temas aplicados en el proyecto</h2>

### 📦 Variables

<p align="justify">En este proyecto se utilizan variables para almacenar la opción seleccionada en el menú, controlar la cantidad de antenas registradas, generar identificadores, recorrer los arreglos y seleccionar la antena que se desea editar, buscar o eliminar. También se utilizan variables para guardar temporalmente los identificadores introducidos por el usuario y calcular la posición correspondiente dentro de los arreglos. Cada variable cumple una función específica dentro de las operaciones de gestión de antenas.</p>

🔢 **Opcion:** Almacena la opción seleccionada por el usuario en el menú principal.

📊 **Total:** Almacena la cantidad actual de antenas registradas.

🆔 **Id:** Genera el identificador de una nueva antena mediante la operación `total + 1`.

🔄 **I:** Funciona como contador en los ciclos `for` y permite recorrer los arreglos.

🔎 **IdBuscar:** Almacena el identificador introducido para seleccionar una antena que se desea editar.

🔍 **IdBusqueda:** Almacena el identificador utilizado para buscar una antena.

🗑️ **IdEliminar:** Almacena el identificador de la antena que se desea eliminar.

📍 **Posicion:** Permite obtener el índice del arreglo correspondiente al identificador seleccionado mediante la operación `id - 1`.

### 🗃️ Arreglos

<p align="justify">En este proyecto se utilizan siete arreglos paralelos para almacenar la información de cada antena. Cada arreglo tiene una capacidad de <b>10 posiciones</b> y utiliza el mismo índice para representar los datos correspondientes a una misma antena. Por ejemplo, la información de una antena almacenada en la posición <b>0</b> se encuentra distribuida entre <b>nombres[0], ubicaciones[0], tipos[0], frecuencias[0], alturas[0], coberturas[0] y estados[0]</b>. Esta organización permite recorrer, buscar, modificar, mostrar y eliminar los registros de manera ordenada.</p>

📝 **Nombres[10]:** Almacena los nombres de las antenas registradas.

📍 **Ubicaciones[10]:** Almacena las ubicaciones de las antenas.

📡 **Tipos[10]:** Almacena los tipos de antenas.

📶 **Frecuencias[10]:** Almacena las frecuencias de operación expresadas en MHz.

📏 **Alturas[10]:** Almacena las alturas de las antenas expresadas en metros.

🌐 **Coberturas[10]:** Almacena las coberturas de las antenas expresadas en kilómetros.

⚙️ **Estados[10]:** Almacena los estados de funcionamiento de las antenas.

### 🔀 Estructuras condicionales

<p align="justify">En este proyecto se utilizan las estructuras <b>if</b> y <b>else</b> para comprobar si existen antenas registradas antes de realizar determinadas operaciones, verificar que el identificador seleccionado se encuentre dentro del rango permitido y determinar si el usuario puede continuar con la operación solicitada. Estas condiciones permiten que el programa responda de manera diferente según la cantidad de registros almacenados y el resultado de cada comprobación.</p>

### 🔄 Estructuras repetitivas

<p align="justify">En este proyecto se utilizan los ciclos <b>for</b> y <b>do-while</b>. Los ciclos <b>for</b> permiten recorrer los arreglos para mostrar la información de las antenas registradas y desplazar los datos durante el proceso de eliminación. Por otro lado, el ciclo <b>do-while</b> mantiene activo el menú principal y permite que el usuario realice diferentes operaciones hasta seleccionar la opción <b>6) salir</b>. Estas estructuras facilitan la repetición de instrucciones y el control de los registros almacenados.</p>

### 🎯 Estructura switch

<p align="justify">El programa utiliza la estructura <b>switch</b> para evaluar el valor almacenado en la variable <b>opcion</b> y ejecutar el bloque de instrucciones correspondiente. Cada caso representa una operación específica del sistema: <b>registrar, editar, listar, buscar, eliminar o salir</b>. También se utiliza la sección <b>default</b> para mostrar el mensaje <b>"Opcion no valida."</b> cuando el usuario introduce un número que no coincide con ninguna de las opciones definidas en el menú.</p>

### 🔢 Dimensionamiento de arreglos

<p align="justify">En este proyecto se utilizan arreglos de tipo <b>String</b> y <b>double</b>, declarados con una capacidad de <b>10 posiciones</b>. Los arreglos de tipo String almacenan el nombre, la ubicación, el tipo y el estado de cada antena, mientras que los arreglos de tipo double almacenan la frecuencia, la altura y la cobertura. La cantidad de registros ocupados se controla mediante la variable <b>total</b>, que permite identificar cuántas posiciones contienen información de antenas registradas. Aunque los arreglos tienen diez posiciones disponibles, el programa no incluye una condición que controle el límite antes de realizar un nuevo registro.</p>

### 🔄 Reorganización de registros

<p align="justify">Cuando se selecciona una antena para eliminarla, el programa utiliza un ciclo <b>for</b> que comienza en la posición seleccionada y continúa hasta <b>total - 1</b>. En cada repetición, los datos de la posición siguiente se copian sobre la posición actual en los siete arreglos: <b>nombres, ubicaciones, tipos, frecuencias, alturas, coberturas y estados</b>. Después, la variable <b>total</b> disminuye en uno. De esta manera, las antenas posteriores ocupan las posiciones disponibles sin dejar espacios vacíos entre los registros activos. El código no limpia explícitamente los valores que quedan en la última posición después de la eliminación, pero esa posición deja de formar parte de los registros activos porque el contador disminuye.</p>

<h2 align="center">¿Cómo se implementaron las operaciones crud en el proyecto?</h2>

<p align="justify">Las operaciones <b>crud</b> se implementaron mediante las opciones del menú principal, permitiendo administrar las antenas registradas. La operación <b>crear</b> corresponde a <b>registrar antena</b>, donde se introducen los datos de una nueva antena; <b>leer</b> se realiza mediante las opciones <b>buscar antena y listar antenas</b>, que permiten consultar la información almacenada; <b>actualizar</b> corresponde a <b>editar antena</b>, donde se modifican los datos de un registro existente; y <b>eliminar</b> se realiza mediante la opción <b>eliminar antena</b>. Estas operaciones utilizan variables, arreglos, estructuras condicionales y ciclos para gestionar la información almacenada temporalmente durante la ejecución del programa.</p>

<h2 align="center">Diagrama de flujo del proyecto</h2>

<img src="./antena_de_comunicaciones.png" alt="diagrama de flujo de antena de comunicaciones" width="100%">

<h2 align="center">🛡️ Validaciones del programa</h2>

### 📭 No existen antenas registradas

<p align="justify">Esta comprobación se utiliza en las opciones de <b>editar, listar, buscar y eliminar</b>. El programa verifica si la variable <b>total</b> es igual a <b>0</b> y, si no existen antenas registradas, muestra el mensaje <b>"No existen antenas registradas."</b>. Esta condición evita continuar con las operaciones que necesitan información almacenada cuando el sistema está vacío.</p>

### 🔢 Selección de antenas

<p align="justify">El programa utiliza los identificadores introducidos por el usuario para seleccionar las antenas que desea editar, buscar o eliminar. Antes de realizar estas operaciones, comprueba que el identificador sea mayor o igual a <b>1</b> y menor o igual al valor de <b>total</b>. Si el identificador se encuentra dentro del rango permitido, calcula la posición correspondiente mediante la operación <b>id - 1</b>. Esta comprobación evita acceder a posiciones que no corresponden a antenas registradas.</p>

### ❌ ID no encontrada

<p align="justify">Esta validación se utiliza en las opciones de <b>editar, buscar y eliminar</b>. Cuando el usuario introduce un identificador que no se encuentra dentro del rango de antenas registradas, el programa muestra el mensaje <b>"ID no encontrada."</b>. De esta manera, evita continuar con la operación cuando el identificador seleccionado no corresponde a un registro existente.</p>

### ⚠️ Capacidad de almacenamiento

<p align="justify">Los siete arreglos utilizados en el programa tienen una capacidad fija de <b>10 posiciones</b>. Sin embargo, el código actual no incluye una condición que compruebe si la cantidad de antenas registradas es menor que la capacidad disponible antes de realizar un nuevo registro. Por este motivo, si se intenta almacenar una antena cuando las diez posiciones ya están ocupadas, el programa puede generar un error de tipo <b>ArrayIndexOutOfBoundsException</b>. Esta es una limitación que puede corregirse incorporando una validación de capacidad en la opción de registro.</p>

### ⚠️ Opción inválida

<p align="justify">La estructura <b>switch</b> incluye la sección <b>default</b>, que muestra el mensaje <b>"Opcion no valida."</b> cuando el usuario introduce un número que no corresponde a ninguna de las seis opciones definidas en el menú. Esta comprobación permite informar al usuario cuando selecciona una opción que no está disponible en el sistema.</p>

<h2 align="center">🎯 Objetivo del proyecto</h2>

<p align="justify">El objetivo principal de este proyecto es fortalecer la <b>lógica de programación</b> mediante el desarrollo de un sistema de gestión de antenas en <b>Java</b>. A través de su construcción se busca aplicar los conocimientos adquiridos sobre variables, arreglos, estructuras condicionales, ciclos repetitivos y estructuras de selección, integrándolos para resolver un problema de manera organizada. Además, el proyecto permite comprender cómo registrar, consultar, modificar y eliminar información en una aplicación de consola, estableciendo una base para desarrollar sistemas de gestión más completos con otros lenguajes y tecnologías.</p>

<img width="100%" src="https://capsule-render.vercel.app/api?type=waving&color=0:ED8B00,100:ED8B00&height=110&section=footer&text=%C2%A9%202026%20%7C%20L%C3%B3gica%20de%20programaci%C3%B3n%20hecha%20en%20java%20%7C%20antena%20de%20comunicaciones&fontSize=14&fontColor=FFFFFF&fontAlignY=87.5"/>