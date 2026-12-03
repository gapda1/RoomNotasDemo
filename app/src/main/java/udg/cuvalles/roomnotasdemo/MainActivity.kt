package udg.cuvalles.roomnotasdemo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch
import udg.cuvalles.roomnotasdemo.ui.theme.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            RoomNotasDemoTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    containerColor = GrisFondo
                ) { innerPadding ->
                    PantallaNotasRoom(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun PantallaNotasRoom(modifier: Modifier = Modifier) {

    val context = LocalContext.current
    val db = remember { AppDatabase.getDatabase(context) }
    val notaDao = remember { db.notaDao() }
    val notas by notaDao.obtenerTodas().collectAsState(
        initial = emptyList()
    )

    val scope = rememberCoroutineScope()

    var titulo by remember { mutableStateOf("") }
    var contenido by remember { mutableStateOf("") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(GrisFondo)
            .padding(16.dp)
    ) {

        // Encabezado
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(
                containerColor = AzulOscuro
            )
        ) {
            Column(
                modifier = Modifier.padding(20.dp)
            ) {
                Text(
                    text = "Mis notas",
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Bold,
                    color = Blanco
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = "Organiza tus ideas y pendientes",
                    fontSize = 14.sp,
                    color = AzulClaro
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Formulario para agregar notas
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(
                containerColor = Blanco
            ),
            elevation = CardDefaults.cardElevation(
                defaultElevation = 3.dp
            )
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {

                Text(
                    text = "Nueva nota",
                    fontSize = 19.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = AzulOscuro
                )

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = titulo,
                    onValueChange = { titulo = it },
                    label = { Text("Título de la nota") },
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(10.dp))

                OutlinedTextField(
                    value = contenido,
                    onValueChange = { contenido = it },
                    label = { Text("Contenido") },
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth(),
                    minLines = 3,
                    maxLines = 5
                )

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = {
                        if (
                            titulo.isNotBlank() &&
                            contenido.isNotBlank()
                        ) {
                            scope.launch {
                                notaDao.insertar(
                                    NotaEntity(
                                        titulo = titulo.trim(),
                                        contenido = contenido.trim()
                                    )
                                )

                                titulo = ""
                                contenido = ""
                            }
                        }
                    },
                    enabled = titulo.isNotBlank() &&
                            contenido.isNotBlank(),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = AzulPrincipal,
                        contentColor = Blanco
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                ) {
                    Text(
                        text = "Guardar nota",
                        fontSize = 16.sp
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(22.dp))

        // Encabezado de notas guardadas
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Notas guardadas",
                fontSize = 19.sp,
                fontWeight = FontWeight.Bold,
                color = AzulOscuro
            )

            Surface(
                shape = RoundedCornerShape(10.dp),
                color = AzulOscuro
            ) {
                Text(
                    text = "${notas.size}",
                    color = Blanco,
                    fontSize = 14.sp,
                    modifier = Modifier.padding(
                        horizontal = 12.dp,
                        vertical = 5.dp
                    )
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Mensaje cuando no existen notas
        if (notas.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Aún no tienes notas guardadas",
                    color = GrisTexto,
                    fontSize = 14.sp
                )
            }
        } else {

            // Lista de notas
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(bottom = 16.dp)
            ) {

                items(notas, key = { it.id }) { nota ->

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Blanco
                        ),
                        elevation = CardDefaults.cardElevation(
                            defaultElevation = 2.dp
                        )
                    ) {

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(IntrinsicSize.Min)
                        ) {

                            // Línea decorativa azul
                            Box(
                                modifier = Modifier
                                    .width(5.dp)
                                    .fillMaxHeight()
                                    .background(AzulPrincipal)
                            )

                            Column(
                                modifier = Modifier
                                    .weight(1f)
                                    .padding(14.dp)
                            ) {

                                Text(
                                    text = nota.titulo,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 17.sp,
                                    color = AzulOscuro
                                )

                                Spacer(
                                    modifier = Modifier.height(6.dp)
                                )

                                Text(
                                    text = nota.contenido,
                                    fontSize = 14.sp,
                                    color = GrisTexto
                                )

                                TextButton(
                                    onClick = {
                                        scope.launch {
                                            notaDao.eliminar(nota)
                                        }
                                    },
                                    modifier = Modifier.align(
                                        Alignment.End
                                    )
                                ) {
                                    Text(
                                        text = "Eliminar",
                                        color = Rojo,
                                        fontWeight = FontWeight.Medium
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}