package org.example.proyectohotel.repository.mapper;

import org.example.proyectohotel.domain.entities.Factura;
import org.example.proyectohotel.repository.dto.FacturaData;

public class FacturaMapper {
    public FacturaData toData(Factura fact) {
        FacturaData fd = new FacturaData();
        fd.totalNoches = fact.getTotalNoches();
        fd.subTotal = fact.getSubTotal();
        fd.rtn = fact.getRtn();
        fd.precioNoche = fact.getPrecioNoche();
        fd.multas = fact.getMultas();
        fd.impuestos = fact.getImpuestos();
        fd.id = fact.getId();
        fd.descuentos = fact.getDescuentos();
        fd.cliente = fact.getCliente();
        fd.checkOut = fact.getCheckOut();
        fd.checkIn = fact.getCheckIn();
        fd.total = fact.getTotal();
        fd.idEstadia = fact.getIdEstadia();
        return fd;
    }
    public Factura toEntity(FacturaData fd) {
        Factura fact = new Factura();
        fact.setTotalNoches(fd.totalNoches);
        fact.setCheckOut(fd.checkOut);
        fact.setCliente(fd.cliente);
        fact.setDescuentos(fd.descuentos);
        fact.setId(fd.id);
        fact.setCheckIn(fd.checkIn);
        fact.setIdEstadia(fd.idEstadia);
        fact.setImpuestos(fd.impuestos);
        fact.setPrecioNoche(fd.precioNoche);
        fact.setRtn(fd.rtn);
        fact.setSubTotal(fd.subTotal);
        fact.setTotal(fd.total);
        fact.setMultas(fd.multas);
        return fact;
    }
}
