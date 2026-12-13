package cl.duoc.retron.repository;

import cl.duoc.retron.model.*;
import cl.duoc.retron.utils.Conexion;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class ConsolaRepository {
    private Connection coneLocal;

    public ConsolaRepository() {
    }

    //TIENDA
    public boolean agregarTienda(Tienda t) throws SQLException {
        boolean resp = false;
        try{
            coneLocal = new Conexion().getCone();
            String sql = "INSERT INTO tienda VALUES(?,?,?,?)";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setString(1,t.getRut());
            ps.setString(2,t.getNombre());
            ps.setString(3,t.getTelefono());
            ps.setInt(4,t.getCapacidadTotal());

            int i = ps.executeUpdate();
            if (i==1) {
                resp = true;
            }
        } catch (Exception ex) {
            System.err.println(ex.getMessage());
        } finally {
            coneLocal.close();
        }
        return resp;
    }

    public boolean eliminarTienda(String rut) throws SQLException {
        boolean resp = false;
        try{
            coneLocal = new Conexion().getCone();
            String sql = "DELETE FROM tienda WHERE rut_tienda = ?";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setString(1,rut);
            int i = ps.executeUpdate();
            if (i==1) {
                resp = true;
            }
        } catch (Exception ex) {
            System.err.println(ex.getMessage());
        } finally {
            coneLocal.close();
        }
        return resp;
    }

    public int consultarCapacidad(String rut) throws SQLException {
        int capacidad = 0;
        try {
            coneLocal = new Conexion().getCone();
            String sql = """
                         SELECT capacidad_total - (SELECT COUNT(*) FROM consola WHERE rut_tienda=?)
                         FROM tienda WHERE rut_tienda=?
                         """;
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setString(1,rut);
            ps.setString(2,rut);

            ResultSet rs = ps.executeQuery();
            while (rs.next()){
                capacidad = rs.getInt(1);
            }
        } catch (Exception ex) {
            System.err.println(ex.getMessage());
        } finally {
            coneLocal.close();
        }
        return capacidad;
    }

    public int verificarConsolaAsociada(String rut) throws SQLException {
        int consolasAsociadas = 0;
        try {
            coneLocal = new Conexion().getCone();
            String sql = """
                         SELECT COUNT(*) FROM consola WHERE rut_tienda=?
                         """;
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setString(1,rut);

            ResultSet rs = ps.executeQuery();
            while (rs.next()){
                consolasAsociadas = rs.getInt(1);
            }
        } catch (Exception ex) {
            System.err.println(ex.getMessage());
        } finally {
            coneLocal.close();
        }
        return consolasAsociadas;
    }

    public Tienda obtenerTienda(String rut) throws SQLException {
        Tienda t = null;
        try {
            coneLocal = new Conexion().getCone();
            String sql = "SELECT * FROM tienda WHERE rut_tienda=?";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setString(1, rut);

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                String nombre = rs.getString(2);
                String telefono = rs.getString(3);
                int capacidad = rs.getInt(4);
                t = new Tienda(rut,nombre,telefono,capacidad);
            }
        } catch (Exception ex){
            System.err.println(ex.getMessage());
        } finally {
            coneLocal.close();
        }
        return t;
    }

    public ArrayList<Tienda> obtenerTiendas() throws SQLException {
        ArrayList<Tienda> tiendas = new ArrayList<>();
        Tienda t = null;
        try {
            coneLocal = new Conexion().getCone();
            String sql = "SELECT * FROM tienda";
            PreparedStatement ps = coneLocal.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                String rut = rs.getString(1);
                String nombre = rs.getString(2);
                String telefono = rs.getString(3);
                int capacidad = rs.getInt(4);
                t = new Tienda(rut,nombre,telefono,capacidad);
                tiendas.add(t);
            }
        } catch (Exception ex){
            System.err.println(ex.getMessage());
        } finally {
            coneLocal.close();
        }
        return tiendas;
    }

    //CONSOLA
    public boolean agregarConsola(Consola c) throws SQLException {
        boolean resp = false;
        try{
            coneLocal = new Conexion().getCone();
            String sql = "INSERT INTO consola VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setString(1,c.getCodigo());
            ps.setString(2,c.getModelo());
            ps.setString(3,c.getRegion());
            ps.setString(4,c.getDescripcion());
            ps.setInt(5,c.getCosto());
            ps.setString(6,c.getEstado());
            ps.setString(7,c.getTipo());
            if (c instanceof Original ori){
                ps.setDate(8, Date.valueOf(ori.getFechaLanzamiento()));
                ps.setString(9, ori.getEstadoConservacion());
                ps.setNull(10, Types.INTEGER);
                ps.setNull(11, Types.INTEGER);
                ps.setNull(12, Types.INTEGER);
                ps.setNull(13, Types.VARCHAR);
            } else if (c instanceof Reacondicionada rea) {
                ps.setNull(8, Types.DATE);
                ps.setNull(9, Types.VARCHAR);
                ps.setInt(10, rea.mesesGarantia());
                ps.setInt(11, rea.getPiezasReemplazadas());
                ps.setNull(12, Types.INTEGER);
                ps.setNull(13, Types.VARCHAR);
            } else if (c instanceof ReplicaModerna rep) {
                ps.setNull(8, Types.DATE);
                ps.setNull(9, Types.VARCHAR);
                ps.setInt(10, rep.mesesGarantia());
                ps.setNull(11, Types.INTEGER);
                ps.setInt(12, rep.getCantidadJuegos());
                ps.setString(13, rep.getSalidaVideo());
            }
            ps.setString(14,c.getTienda().getRut());

            int i = ps.executeUpdate();
            if (i==1) {
                resp = true;
            }
        } catch (Exception ex) {
            System.err.println(ex.getMessage());
        } finally {
            coneLocal.close();
        }
        return resp;
    }

    public boolean modificarConsola(Consola c) throws SQLException {
        boolean resp = false;
        try{
            coneLocal = new Conexion().getCone();
            String sql = "UPDATE consola SET modelo=?, region=?, descripcion=?, costo=?, estado=?, tipo=?, fecha_lanzamiento=?, estado_conserva=?, meses_garantia=?, piezas_reemp=?, cant_juegos=?, salida_video=?, rut_tienda=? WHERE codigo=?";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setString(14,c.getCodigo());
            ps.setString(1,c.getModelo());
            ps.setString(2,c.getRegion());
            ps.setString(3,c.getDescripcion());
            ps.setInt(4,c.getCosto());
            ps.setString(5,c.getEstado());
            ps.setString(6,c.getTipo());
            if (c instanceof Original ori){
                ps.setDate(7, Date.valueOf(ori.getFechaLanzamiento()));
                ps.setString(8, ori.getEstadoConservacion());
                ps.setNull(9, Types.INTEGER);
                ps.setNull(10, Types.INTEGER);
                ps.setNull(11, Types.INTEGER);
                ps.setNull(12, Types.VARCHAR);
            } else if (c instanceof Reacondicionada rea) {
                ps.setNull(7, Types.DATE);
                ps.setNull(8, Types.VARCHAR);
                ps.setInt(9, rea.mesesGarantia());
                ps.setInt(10, rea.getPiezasReemplazadas());
                ps.setNull(11, Types.INTEGER);
                ps.setNull(12, Types.VARCHAR);
            } else if (c instanceof ReplicaModerna rep) {
                ps.setNull(7, Types.DATE);
                ps.setNull(8, Types.VARCHAR);
                ps.setInt(9, rep.mesesGarantia());
                ps.setNull(10, Types.INTEGER);
                ps.setInt(11, rep.getCantidadJuegos());
                ps.setString(12, rep.getSalidaVideo());
            }
            ps.setString(13,c.getTienda().getRut());

            int i = ps.executeUpdate();
            if (i==1) {
                resp = true;
            }
        } catch (Exception ex) {
            System.err.println(ex.getMessage());
        } finally {
            coneLocal.close();
        }
        return resp;
    }

    public boolean eliminarConsola(String codigo) throws SQLException {
        boolean resp = false;
        try{
            coneLocal = new Conexion().getCone();
            String sql = "DELETE FROM consola WHERE codigo=?";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setString(1,codigo);

            int i = ps.executeUpdate();
            if (i==1) {
                resp = true;
            }
        } catch (Exception ex) {
            System.err.println(ex.getMessage());
        } finally {
            coneLocal.close();
        }
        return resp;
    }

    public ArrayList<Consola> obtenerConsolas() throws SQLException {
        ArrayList<Consola> consolas = new ArrayList<>();
        Consola c = null;
        try {
            coneLocal = new Conexion().getCone();
            String sql = "SELECT * FROM consola";
            PreparedStatement ps = coneLocal.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                String codigo = rs.getString(1);
                String modelo = rs.getString(2);
                String region = rs.getString(3);
                String descripcion = rs.getString(4);
                int costo = rs.getInt(5);
                String estado = rs.getString(6);
                String tipo = rs.getString(7);
                String rutTienda = rs.getString(14);
                Tienda tienda = obtenerTienda(rutTienda);
                if (tipo.equals("ORIGINAL")) {
                    LocalDate fechaLanzamiento = rs.getDate(8).toLocalDate();
                    String estadoConserva = rs.getString(9);
                    c = new Original(codigo,modelo,region,descripcion,estado,costo,tienda,tipo,estadoConserva,fechaLanzamiento);
                } else if (tipo.equals("REACONDICIONADA")) {
                    int mesesGarantia = rs.getInt(10);
                    int piezasReemp = rs.getInt(11);
                    c = new Reacondicionada(codigo,modelo,region,descripcion,estado,costo,tienda,tipo,mesesGarantia,piezasReemp);
                } else if (tipo.equals("REPLICA")) {
                    int cantidadJuegos = rs.getInt(12);
                    String salidaVideo = rs.getString(13);
                    c = new ReplicaModerna(codigo,modelo,region,descripcion,estado,costo,tienda,tipo,cantidadJuegos,salidaVideo);
                }
                consolas.add(c);
            }
        } catch (Exception ex) {
            System.err.println(ex.getMessage());
        } finally {
            coneLocal.close();
        }
        return consolas;
    }

    public Consola obtenerConsola(String codigo) throws SQLException {
        Consola c = null;
        try {
            coneLocal = new Conexion().getCone();
            String sql = "SELECT * FROM consola WHERE codigo=?";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setString(1,codigo);

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                String modelo = rs.getString(2);
                String region = rs.getString(3);
                String descripcion = rs.getString(4);
                int costo = rs.getInt(5);
                String estado = rs.getString(6);
                String tipo = rs.getString(7);
                String rutTienda = rs.getString(14);
                Tienda tienda = obtenerTienda(rutTienda);
                if (tipo.equals("ORIGINAL")) {
                    LocalDate fechaLanzamiento = rs.getDate(8).toLocalDate();
                    String estadoConserva = rs.getString(9);
                    c = new Original(codigo,modelo,region,descripcion,estado,costo,tienda,tipo,estadoConserva,fechaLanzamiento);
                } else if (tipo.equals("REACONDICIONADA")) {
                    int mesesGarantia = rs.getInt(10);
                    int piezasReemp = rs.getInt(11);
                    c = new Reacondicionada(codigo,modelo,region,descripcion,estado,costo,tienda,tipo,mesesGarantia,piezasReemp);
                } else if (tipo.equals("REPLICA")) {
                    int cantidadJuegos = rs.getInt(12);
                    String salidaVideo = rs.getString(13);
                    c = new ReplicaModerna(codigo,modelo,region,descripcion,estado,costo,tienda,tipo,cantidadJuegos,salidaVideo);
                }
            }
        } catch (Exception ex) {
            System.err.println(ex.getMessage());
        } finally {
            coneLocal.close();
        }
        return c;
    }
}
