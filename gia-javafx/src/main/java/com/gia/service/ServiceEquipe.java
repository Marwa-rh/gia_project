package com.gia.service;

import com.gia.dao.DaoEquipe;
import com.gia.modele.EquipeTechnique;
import com.gia.modele.Specialite;
import java.util.List;

public class ServiceEquipe {
    private final DaoEquipe equipeDao = new DaoEquipe();
    public List<EquipeTechnique> listerEquipes() { return equipeDao.listerTous(); }
    public EquipeTechnique equipePour(Specialite s) { return equipeDao.listerParSpecialite(s); }
}
