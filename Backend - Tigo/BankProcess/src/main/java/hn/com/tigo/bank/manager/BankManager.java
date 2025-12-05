/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.bank.manager;

import hn.com.tigo.bank.dto.BankExcluAutoPayDTO;
import hn.com.tigo.bank.dto.BankFileDetailDTO;
import hn.com.tigo.bank.dto.BankFileIncluExcluDTO;
import hn.com.tigo.bank.dto.BankFileWriteDTO;
import hn.com.tigo.bank.dto.BankFilesProcessDTO;
import hn.com.tigo.bank.dto.BankIncluAndExcluDTO;
import hn.com.tigo.bank.dto.BankPayTempDTO;
import hn.com.tigo.bank.dto.ConfigCycleDTO;
import hn.com.tigo.bank.dto.ConfigErrorDTO;
import hn.com.tigo.bank.dto.DeleteAccountDTO;
import hn.com.tigo.bank.dto.LogIncluProcessDTO;
import hn.com.tigo.bank.dto.NotifyDADTO;
import hn.com.tigo.bank.dto.PendingFtpFileDTO;
import hn.com.tigo.bank.entity.BankExcluAutoPayEntity;
import hn.com.tigo.bank.entity.BankFileIncluExcluEntity;
import hn.com.tigo.bank.entity.BankFileWriteEntity;
import hn.com.tigo.bank.entity.BankFilesDetailEntity;
import hn.com.tigo.bank.entity.BankFilesProcessEntity;
import hn.com.tigo.bank.entity.BankIncluAndExcluEntity;
import hn.com.tigo.bank.entity.BankPayTempEntity;
import hn.com.tigo.bank.entity.ConfigCycleEntity;
import hn.com.tigo.bank.entity.ConfigErrorEntity;
import hn.com.tigo.bank.entity.DeleteAccountEntity;
import hn.com.tigo.bank.entity.LogIncluProcessEntity;
import hn.com.tigo.bank.entity.NotifyDAEntity;
import hn.com.tigo.bank.entity.ParametersEntity;
import hn.com.tigo.bank.entity.PendingFtpFileEntity;
import hn.com.tigo.bank.model.QueryBankRequest;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import javax.sql.DataSource;

/**
 *
 * @author Leovijil
 */
public class BankManager extends SessionBase{
    
    public BankManager(final DataSource dataSource) throws PersistenceException{
        super(dataSource);
    }
    
    public BankFileIncluExcluDTO selectByCreated(final String uuid) throws PersistenceException {
        BankFileIncluExcluEntity entity = null;
	try {
            entity = new BankFileIncluExcluEntity(this);
            BankFileIncluExcluDTO response = entity.selectByCreated(uuid);
            return response;
	} catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
	}
    }
    
    public List<BankFileWriteDTO> selectById(final String id) throws PersistenceException {
        BankFileWriteEntity entity = null;
	try {
            entity = new BankFileWriteEntity(this);
            List<BankFileWriteDTO> response = entity.selectById(id);
            return response;
	} catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
	}
    }
    
    public List<BankPayTempDTO> selectByIdBakWrite(final String id) throws PersistenceException {
        BankPayTempEntity entity = null;
	try {
            entity = new BankPayTempEntity(this);
            List<BankPayTempDTO> response = entity.getAllByIdBankWrite(id);
            return response;
	} catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
	}
    }
    
    public List<BankPayTempDTO> selectBynumber(final String id) throws PersistenceException {
        BankPayTempEntity entity = null;
	try {
            entity = new BankPayTempEntity(this);
            List<BankPayTempDTO> response = entity.getAllByNumber(id);
            return response;
	} catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
	}
    }
    
    public List<BankPayTempDTO> getAllDeleteSubscriber(final String id, String errorBank) throws PersistenceException {
        BankPayTempEntity entity = null;
	try {
            entity = new BankPayTempEntity(this);
            List<BankPayTempDTO> response = entity.getAllDeleteSubscriber(id, errorBank);
            return response;
	} catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
	}
    }
    
    public List<BankExcluAutoPayDTO> selectByIdBakProcess(final String id) throws PersistenceException {
        BankExcluAutoPayEntity entity = null;
	try {
            entity = new BankExcluAutoPayEntity(this);
            List<BankExcluAutoPayDTO> response = entity.getByIdBankProcess(id);
            return response;
	} catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
	}
    }
    
    public List<BankFileWriteDTO> selectByCycleBank(final String id, final String bank, final long quantity) throws PersistenceException {
        BankFileWriteEntity entity = null;
	try {
            entity = new BankFileWriteEntity(this);
            List<BankFileWriteDTO> response = entity.selectByCycleBank(id, bank, quantity);
            return response;
	} catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
	}
    }
    
    public List<BankFilesProcessDTO> getProcessFile(final QueryBankRequest request) throws PersistenceException {
        BankFilesProcessEntity entity = null;
	try {
            entity = new BankFilesProcessEntity(this);
            List<BankFilesProcessDTO> response = entity.getProcessFile(request);
            return response;
	} catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
	}
    }
    
    public ConfigCycleDTO getCycleFile(final String id) throws PersistenceException {
        ConfigCycleEntity entity = null;
	try {
            entity = new ConfigCycleEntity(this);
            return entity.getAllCyclesConfig(id);
	} catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
	}
    }
    
    public List<BankFileDetailDTO> getDetailFile(final String bankFileId) throws PersistenceException {
        BankFilesDetailEntity entity = null;
	try {
            entity = new BankFilesDetailEntity(this);
            List<BankFileDetailDTO> response = entity.getDetailFile(bankFileId);
            return response;
	} catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
	}
    }
    
    public void savePendingFilesProcess(final PendingFtpFileDTO dto) throws PersistenceException {
	PendingFtpFileEntity entity = null;
	try {
            entity = new PendingFtpFileEntity(this);
            entity.savePendingFilesProcess(dto);
	} catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
	}
    }
    
    public void updateBankFileWrite(final String base64Bank, final String fileNameBank, final String id) throws PersistenceException {
	BankFileWriteEntity entity = null;
	try {
            entity = new BankFileWriteEntity(this);
            entity.updateBankFileWrite(base64Bank, fileNameBank, id);
	} catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
	}
    }
    
    public void updateEmailsDA(final String emails) throws PersistenceException {
	ParametersEntity entity = null;
	try {
            entity = new ParametersEntity(this);
            entity.updateEmailsDA(emails);
	} catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
	}
    }
    
    public void updateBankFileWriteStatus(final long status, final String id) throws PersistenceException {
	BankFileWriteEntity entity = null;
	try {
            entity = new BankFileWriteEntity(this);
            entity.updateBankFileWriteStatus(status, id);
	} catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
	}
    }
    
    public List<BankIncluAndExcluDTO> selectBankIncluAndExclu(final String id) throws PersistenceException {
        BankIncluAndExcluEntity entity = null;
	try {
            entity = new BankIncluAndExcluEntity(this);
            return entity.selectBankIncluAndExclu(id);
	} catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
	}
    }
    
    public void insertBankIncluAndExclu(final BankIncluAndExcluDTO dto) throws PersistenceException {
	BankIncluAndExcluEntity entity = null;
	try {
            entity = new BankIncluAndExcluEntity(this);
            entity.insertBankIncluAndExclu(dto);
	} catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
	}
    }
    
    public void insertNotifyDA(final NotifyDADTO dto) throws PersistenceException {
	NotifyDAEntity entity = null;
	try {
            entity = new NotifyDAEntity(this);
            entity.insertNotifyDA(dto);
	} catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
	}
    }
    
    public DeleteAccountDTO selectByUUID(final String id) throws PersistenceException {
        DeleteAccountEntity entity = null;
	try {
            entity = new DeleteAccountEntity(this);
            return entity.selectByUUID(id);
	} catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
	}
    }
    
    public void insertBankDeleteStatus(final String id, final String json) throws PersistenceException {
	DeleteAccountEntity entity = null;
	try {
            entity = new DeleteAccountEntity(this);
            entity.insertBankDeleteStatus(id, json);
	} catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
	}
    }
    
    public ConfigErrorDTO getConfigError(final long idBank, final String code) throws PersistenceException {
        ConfigErrorEntity entity = null;
	try {
            entity = new ConfigErrorEntity(this);
            return entity.getConfigError(idBank, code);
	} catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
	}
    }
    
    public HashMap<String, String> listAllParam() throws PersistenceException {
        ParametersEntity entity = null;
        try {
            entity = new ParametersEntity(this);
            HashMap<String, String> response = entity.listAllParam();
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }
    
    public List<PendingFtpFileDTO> selectFileStatus(final String file) throws PersistenceException {
        PendingFtpFileEntity entity = null;
	try {
            entity = new PendingFtpFileEntity(this);
            return entity.SelectFileStatus(file);
	} catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
	}
    }
    
    public void processInclu(final String account) throws PersistenceException {
	LogIncluProcessEntity entity = null;
	try {
            entity = new LogIncluProcessEntity(this);
            entity.processInclu(account);
	} catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
	}
    }
    
    public List<LogIncluProcessDTO> getLogIncluProcess(final String dateInt, final String dateEnd) throws PersistenceException {
        LogIncluProcessEntity entity = null;
	try {
            entity = new LogIncluProcessEntity(this);
            return entity.getLogIncluProcess(dateInt, dateEnd);
	} catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
	}
    }
    
    public void saveLogProcessInclu(final String uuid,final String phone,final String comment, final String account,final String user) throws PersistenceException {
	LogIncluProcessEntity entity = null;
	try {
            entity = new LogIncluProcessEntity(this);
            entity.saveLogIncluProcess(uuid, phone, comment, account, user);
	} catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
	}
    }
}
