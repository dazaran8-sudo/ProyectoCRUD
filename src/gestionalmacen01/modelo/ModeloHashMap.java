
/**
 * Write a description of class ModeloHaspMap here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
package gestionalmacen01.modelo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;


public class ModeloHashMap implements ModeloAbs
{
    private HashMap <Integer,Producto> mapa;


    public ModeloHashMap()
    {
       mapa=new HashMap  <Integer,Producto>();
    }

	@Override
	public boolean insertarProducto(Producto p) {
		if (mapa.containsKey(p.codigo)) {
			return false;
		}
		mapa.put(p.codigo, p);
		return true;
	}

	@Override
	public boolean borrarProducto(int codigo) {
		return (mapa.remove(codigo)!=null);
	}

	@Override
	public boolean modificarProducto(Producto nuevo) {
		if (mapa.containsKey(nuevo.codigo)) {
			mapa.put(nuevo.codigo, nuevo);
			return true;
		}
		return false;
	}

	@Override
	public Producto buscarProducto(int codigo) {
		return mapa.get(codigo);
	}

	@Override
	public void imprimirProductosTodos() {
		for (Producto p : mapa.values()) {
			System.out.println(p.toString());
		}
	}

	@Override
	public List<Producto> obtenerProductos() {
		return new ArrayList<Producto>(mapa.values());
	}

	@Override
	public List<Producto> obtenerProductosStockMin() {
		List<Producto> listaStockMin = new ArrayList<Producto>();
		for (Producto p : mapa.values()) {
			if(p.stock <= p.stock_min) {	
				listaStockMin.add(p);
			}
		}
		return listaStockMin;
	}

  
}
