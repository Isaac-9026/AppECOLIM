package com.example.appecolim;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.example.appecolim.entidades.Instalacion;
import com.example.appecolim.entidades.Registro;
import com.example.appecolim.entidades.TipoResiduo;
import com.example.appecolim.entidades.Trabajador;

import java.util.ArrayList;

public class DBAccess extends SQLiteOpenHelper {

    //Constantes
    private static final String NOMBRE_BD = "ECOLIM.db";
    private static final int VERSION_BD = 1;

    //tablas
    private static final String TABLA_TRABAJADORES ="CREATE TABLE IF NOT EXISTS trabajadores (" +
            "id_trabajador INTEGER PRIMARY KEY AUTOINCREMENT," +
            "nombres TEXT NOT NULL," +
            "apellidos TEXT NOT NULL" +
            ");";

    private static final String TABLA_INSTALACIONES ="CREATE TABLE IF NOT EXISTS instalaciones (" +
            "id_instalacion INTEGER PRIMARY KEY AUTOINCREMENT," +
            "nombre_instalacion TEXT NOT NULL UNIQUE" +
            ");";

    private static final String TABLA_TIPOS_RESIDUOS = "CREATE TABLE IF NOT EXISTS tipos_residuos (" +
            "id_residuo INTEGER PRIMARY KEY AUTOINCREMENT," +
            "nombre_residuo TEXT NOT NULL UNIQUE" +
            ");";

    private static final String TABLA_REGISTROS = "CREATE TABLE IF NOT EXISTS registros (" +
            "id_registro INTEGER PRIMARY KEY AUTOINCREMENT," +
            "fecha TEXT NOT NULL," +
            "cantidad REAL NOT NULL," +
            "area TEXT NOT NULL," +
            "observaciones TEXT," +
            "id_trabajador INTEGER NOT NULL," +
            "id_instalacion INTEGER NOT NULL," +
            "id_residuo INTEGER NOT NULL," +
            "FOREIGN KEY (id_trabajador) REFERENCES trabajadores(id_trabajador)," +
            "FOREIGN KEY (id_instalacion) REFERENCES instalaciones(id_instalacion)," +
            "FOREIGN KEY (id_residuo) REFERENCES tipos_residuos(id_residuo)" +
            ");";

    public DBAccess(Context context) {
        super(context, NOMBRE_BD, null, VERSION_BD);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(TABLA_TRABAJADORES);
        db.execSQL(TABLA_INSTALACIONES);
        db.execSQL(TABLA_TIPOS_RESIDUOS);
        db.execSQL(TABLA_REGISTROS);

        insertarDatosPrueba(db);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS registros");
        db.execSQL("DROP TABLE IF EXISTS trabajadores");
        db.execSQL("DROP TABLE IF EXISTS instalaciones");
        db.execSQL("DROP TABLE IF EXISTS tipos_residuos");
        onCreate(db);
    }

    private void insertarDatosPrueba(SQLiteDatabase db) {
        ContentValues cv = new ContentValues();

        //Trabajadores
        cv.put("nombres", "David");
        cv.put("apellidos", "Perez");
        db.insert("trabajadores", null, cv);

        cv.clear();
        cv.put("nombres", "Mario");
        cv.put("apellidos", "Moron");
        db.insert("trabajadores", null, cv);

        cv.clear();
        cv.put("nombres", "Luis");
        cv.put("apellidos", "Merino");
        db.insert("trabajadores", null, cv);

        cv.clear();
        cv.put("nombres", "Luisa");
        cv.put("apellidos", "Roca");
        db.insert("trabajadores", null, cv);

        //instalaciones
        cv.clear();
        cv.put("nombre_instalacion", "Planta Industrial TecnoSur");
        db.insert("instalaciones", null, cv);

        cv.clear();
        cv.put("nombre_instalacion", "Planta Industrial Valle");
        db.insert("instalaciones", null, cv);

        cv.clear();
        cv.put("nombre_instalacion", "Fabrica del Sur");
        db.insert("instalaciones", null, cv);

        //tipos residuos
        cv.clear();
        cv.put("nombre_residuo", "Plástico");
        db.insert("tipos_residuos", null, cv);

        cv.clear();
        cv.put("nombre_residuo", "Papel");
        db.insert("tipos_residuos", null, cv);

        cv.clear();
        cv.put("nombre_residuo", "Vidrio");
        db.insert("tipos_residuos", null, cv);

        cv.clear();
        cv.put("nombre_residuo", "Cartón");
        db.insert("tipos_residuos", null, cv);

        cv.clear();
        cv.put("nombre_residuo", "Metal");
        db.insert("tipos_residuos", null, cv);

        cv.clear();
        cv.put("nombre_residuo", "Otro");
        db.insert("tipos_residuos", null, cv);

    }

    public ArrayList<Trabajador> listarTrabajadores() {
        SQLiteDatabase db = getReadableDatabase();
        ArrayList<Trabajador> lista = new ArrayList<>();

        Cursor cursor = db.rawQuery("SELECT * FROM trabajadores", null);

        while (cursor.moveToNext()) {

            lista.add(new Trabajador(
                    cursor.getInt(0),
                    cursor.getString(1),
                    cursor.getString(2)
            ));
        }

        cursor.close();
        db.close();

        return lista;
    }

    public ArrayList<Instalacion> listarInstalaciones() {
        SQLiteDatabase db = getReadableDatabase();
        ArrayList<Instalacion> lista = new ArrayList<>();

        Cursor cursor = db.rawQuery("SELECT * FROM instalaciones", null);

        while (cursor.moveToNext()) {

            lista.add(new Instalacion(
                    cursor.getInt(0),
                    cursor.getString(1)
            ));
        }

        cursor.close();
        db.close();

        return lista;
    }

    public ArrayList<TipoResiduo> listarTipoResiduos() {
        SQLiteDatabase db = getReadableDatabase();
        ArrayList<TipoResiduo> lista = new ArrayList<>();

        Cursor cursor = db.rawQuery("SELECT * FROM tipos_residuos", null);

        while (cursor.moveToNext()) {

            lista.add(new TipoResiduo(
                    cursor.getInt(0),
                    cursor.getString(1)
            ));
        }

        cursor.close();
        db.close();

        return lista;
    }

    public long agregarRegistro(Registro registro) {
        SQLiteDatabase db = getWritableDatabase();

        ContentValues cv = new ContentValues();

        cv.put("fecha", registro.getFecha());
        cv.put("cantidad", registro.getCantidad());
        cv.put("area", registro.getArea());
        cv.put("observaciones", registro.getObservaciones());
        cv.put("id_trabajador", registro.getIdTrabajador());
        cv.put("id_instalacion", registro.getIdInstalacion());
        cv.put("id_residuo", registro.getIdResiduo());

        long id = db.insert("registros", "id_registro", cv);

        db.close();

        return id;
    }

    public ArrayList<Registro> listarRegistros(){

        SQLiteDatabase db = getReadableDatabase();

        ArrayList<Registro> lista = new ArrayList<>();

        String query = "SELECT r.id_registro, r.fecha, r.cantidad, r.area, r.observaciones, " +
                "t.nombres || ' ' || t.apellidos as trabajador, " +
                "i.nombre_instalacion, " +
                "tr.nombre_residuo " +
                "FROM registros r " +
                "INNER JOIN trabajadores t ON r.id_trabajador = t.id_trabajador " +
                "INNER JOIN instalaciones i ON r.id_instalacion = i.id_instalacion " +
                "INNER JOIN tipos_residuos tr ON r.id_residuo = tr.id_residuo " +
                "ORDER BY r.id_registro DESC";

        Cursor cursor = db.rawQuery(query, null);

        while(cursor.moveToNext()){

            Registro r = new Registro();

            r.setIdRegistro(cursor.getInt(0));
            r.setFecha(cursor.getString(1));
            r.setCantidad(cursor.getDouble(2));
            r.setArea(cursor.getString(3));
            r.setObservaciones(cursor.getString(4));
            r.setNombreTrabajador(cursor.getString(5));
            r.setNombreInstalacion(cursor.getString(6));
            r.setNombreResiduo(cursor.getString(7));

            lista.add(r);
        }

        cursor.close();
        db.close();

        return lista;
    }

    public ArrayList<Registro> buscarPorFecha(String fecha){
        SQLiteDatabase db = getReadableDatabase();
        ArrayList<Registro> lista = new ArrayList<>();

        String query = "SELECT r.id_registro, r.fecha, r.cantidad, r.area, r.observaciones, " +
                "t.nombres || ' ' || t.apellidos, i.nombre_instalacion, tr.nombre_residuo " +
                "FROM registros r " +
                "INNER JOIN trabajadores t ON r.id_trabajador = t.id_trabajador " +
                "INNER JOIN instalaciones i ON r.id_instalacion = i.id_instalacion " +
                "INNER JOIN tipos_residuos tr ON r.id_residuo = tr.id_residuo " +
                "WHERE r.fecha LIKE ?";

        Cursor cursor = db.rawQuery(query,new String[]{"%"+fecha+"%"});

        while(cursor.moveToNext()){

            Registro r = new Registro();

            r.setIdRegistro(cursor.getInt(0));
            r.setFecha(cursor.getString(1));
            r.setCantidad(cursor.getDouble(2));
            r.setArea(cursor.getString(3));
            r.setObservaciones(cursor.getString(4));
            r.setNombreTrabajador(cursor.getString(5));
            r.setNombreInstalacion(cursor.getString(6));
            r.setNombreResiduo(cursor.getString(7));

            lista.add(r);
        }

        cursor.close();
        db.close();

        return lista;
    }

    public void eliminarRegistro(int id){
        SQLiteDatabase db = getWritableDatabase();

        db.delete("registros","id_registro=?",new String[]{String.valueOf(id)});

        db.close();
    }

    public double obtenerTotalResiduos(){

        SQLiteDatabase db = getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT SUM(cantidad) FROM registros",null);

        double total = 0;

        if(cursor.moveToFirst()){
            total = cursor.getDouble(0);
        }

        cursor.close();
        db.close();

        return total;
    }

    public int contarRegistros(){
        SQLiteDatabase db = getReadableDatabase();

        int total = 0;

        Cursor cursor = db.rawQuery("SELECT COUNT(*) FROM registros",null);

        if(cursor.moveToFirst()){
            total = cursor.getInt(0);
        }

        cursor.close();
        db.close();

        return total;
    }

    public Registro buscarRegistroPorID(int id){

        SQLiteDatabase db = getReadableDatabase();

        Registro r = null;

        String query = "SELECT * FROM registros WHERE id_registro=?";

        Cursor cursor = db.rawQuery(query,new String[]{String.valueOf(id)});

        if(cursor.moveToFirst()){

            r = new Registro();

            r.setIdRegistro(cursor.getInt(0));
            r.setFecha(cursor.getString(1));
            r.setCantidad(cursor.getDouble(2));
            r.setArea(cursor.getString(3));
            r.setObservaciones(cursor.getString(4));
            r.setIdTrabajador(cursor.getInt(5));
            r.setIdInstalacion(cursor.getInt(6));
            r.setIdResiduo(cursor.getInt(7));
        }

        cursor.close();
        db.close();

        return r;
    }

    public boolean actualizarRegistro(int id, Registro registro){
        SQLiteDatabase db = getWritableDatabase();

        ContentValues cv = new ContentValues();

        cv.put("fecha", registro.getFecha());
        cv.put("cantidad", registro.getCantidad());
        cv.put("area", registro.getArea());
        cv.put("observaciones", registro.getObservaciones());
        cv.put("id_trabajador", registro.getIdTrabajador());
        cv.put("id_instalacion", registro.getIdInstalacion());
        cv.put("id_residuo", registro.getIdResiduo());

        int filas = db.update("registros",cv,"id_registro=?",new String[]{String.valueOf(id)});

        db.close();

        return filas > 0;
    }
}