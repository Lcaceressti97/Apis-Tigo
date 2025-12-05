package hn.tigo.com.group.session;

import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.tigo.com.group.dto.AccountDto;
import hn.tigo.com.group.dto.ClientByGroupDTO;
import hn.tigo.com.group.dto.GroupAccountDTO;
import hn.tigo.com.group.dto.GroupDto;
import hn.tigo.com.group.dto.QueryGroupDto;
import hn.tigo.com.group.entity.AccountEntity;
import hn.tigo.com.group.entity.ClientByGroupEntity;
import hn.tigo.com.group.entity.GroupAccounEntity;
import hn.tigo.com.group.entity.GroupEntity;
import hn.tigo.com.group.entity.QueryGroupEntity;
import java.util.List;
import javax.sql.DataSource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tigo.com.hn.gruopsinvoice.model.RequestCreateAccount;
import tigo.com.hn.gruopsinvoice.model.RequestCreateGroup;

 /**
 * this class is used for call all entity methods
 * Class GroupInvoiceManager. 
 * @author Edwin.Zambrano
 */
public class GroupInvoiceManager extends SessionBase {

    private static final Logger LOGGER = LoggerFactory.getLogger(GroupInvoiceManager.class);

    public GroupInvoiceManager(final DataSource dataSource) throws PersistenceException {
        super(dataSource);
    }

    public List<AccountDto> getConfigAccount(final String id) throws PersistenceException {
        AccountEntity entity = null;
        try {
            entity = new AccountEntity(this);
            List<AccountDto> response = entity.getConfigAccount(id);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }
    
    public List<AccountDto> getAccountByClient(final String id) throws PersistenceException {
        AccountEntity entity = null;
        try {
            entity = new AccountEntity(this);
            List<AccountDto> response = entity.getAccountByClient(id);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    public int InsertAccount(final RequestCreateAccount data) throws PersistenceException {
        AccountEntity entity = null;
        try {
            entity = new AccountEntity(this);
            return entity.InsertAccount(data);
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }
    
    public int UpdateAccount(final long status, final String id) throws PersistenceException {
        AccountEntity entity = null;
        try {
            entity = new AccountEntity(this);
            return entity.UpdateAccount(status, id);
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    public AccountDto findAccount(final String id) throws PersistenceException {
        AccountEntity entity = null;
        try {
            entity = new AccountEntity(this);
            AccountDto response = entity.findAccount(id);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    public List<GroupDto> getGroup(final String idGroup) throws PersistenceException {
        GroupEntity entity = null;
        try {
            entity = new GroupEntity(this);
            List<GroupDto> response = entity.getConfigGroup(idGroup);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    public int InsertGroup(final RequestCreateGroup data) throws PersistenceException {
        GroupEntity entity = null;
        try {
            entity = new GroupEntity(this);
            return entity.InsertGroup(data);
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }
    
    public int disabledGroup(final RequestCreateGroup data) throws PersistenceException {
        GroupEntity entity = null;
        try {
            entity = new GroupEntity(this);
            return entity.disabledGroup(data);
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }
    
    public int updateGroup(final RequestCreateGroup data) throws PersistenceException {
        GroupEntity entity = null;
        try {
            entity = new GroupEntity(this);
            return entity.updateGroup(data);
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    public int InsertGroupAccount(final long integrationId, final long groupId) throws PersistenceException {
        GroupAccounEntity entity = null;
        try {
            entity = new GroupAccounEntity(this);
            return entity.InsertGroupAccount(integrationId, groupId);
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }
    
    public List<GroupAccountDTO> getGroupAccountandAcct(final long acctClient, final long groupClient) throws PersistenceException {
        GroupAccounEntity entity = null;
        try {
            entity = new GroupAccounEntity(this);
            List<GroupAccountDTO> response = entity.getGroupAccountandAcct(acctClient, groupClient);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }
    
    public void DeleteGroupAccount(final long idGc) throws PersistenceException {
        GroupAccounEntity entity = null;
        try {
            entity = new GroupAccounEntity(this);
            entity.DeleteGroupAccount(idGc);
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }
    
    public ClientByGroupDTO getClientAndIdgc(final long idGc, final String client) throws PersistenceException {
        ClientByGroupEntity entity = null;
        try {
            entity = new ClientByGroupEntity(this);
            ClientByGroupDTO response = entity.getClientAndIdgc(idGc, client);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }
    
    public int InsertClientByGroupAccount(final long idGC, final String client, final String subscriber) throws PersistenceException {
        ClientByGroupEntity entity = null;
        try {
            entity = new ClientByGroupEntity(this);
            return entity.InsertClientByGroupAccount(idGC, client, subscriber);
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }
    
    public int DeleteClientByGroupAccount(final long idGC) throws PersistenceException {
        ClientByGroupEntity entity = null;
        try {
            entity = new ClientByGroupEntity(this);
            return entity.DeleteClientByGroupAccount(idGC);
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }
    
    public List<QueryGroupDto> getGroupByBillingAccount(final String value) throws PersistenceException {
        QueryGroupEntity entity = null;
        try {
            entity = new QueryGroupEntity(this);
            List<QueryGroupDto> response = entity.getGroupByBillingAccount(value);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }
    
    public List<QueryGroupDto> getGroupByServiceAccount(final String value) throws PersistenceException {
        QueryGroupEntity entity = null;
        try {
            entity = new QueryGroupEntity(this);
            List<QueryGroupDto> response = entity.getGroupByServiceAccount(value);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }
    
    public List<QueryGroupDto> getGroupByClientAccount(final String value) throws PersistenceException {
        QueryGroupEntity entity = null;
        try {
            entity = new QueryGroupEntity(this);
            List<QueryGroupDto> response = entity.getGroupByClientAccount(value);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }
}
