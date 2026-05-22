package auth.dispatcher.demo.config;

import auth.dispatcher.demo.service.GetUserPermissionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.PermissionEvaluator;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Service;

import java.io.Serializable;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

@Service
public class PermissionEvaluatorImpl implements PermissionEvaluator {

    @Autowired
    private GetUserPermissionService getUserPermissionService;

    @Override
    public boolean hasPermission(Authentication authentication, Object targetDomainObject, Object permission) {
        throw new UnsupportedOperationException("hasPermission(Authentication,Object,Object) is not implemented");
    }

    @Override
    public boolean hasPermission(Authentication authentication, Serializable targetId, String targetType, Object permission) {
        if ((targetId == null && targetType == null) || permission == null)
            return true;

        if (authentication.getPrincipal() instanceof UserDetailsImpl){
            return forBasicAuth(authentication, targetId, targetType, permission);
        } else if (authentication.getPrincipal() instanceof String){
            return forTokenAuth(authentication, targetId, targetType, permission);
        } else return false;
    }

    private boolean forTokenAuth(Authentication authentication, Serializable targetId, String targetType, Object permission){
        String objectName = (String) targetId;
        String accessType = (String) permission;

        List<String> authorities = authentication.getAuthorities()
                .stream()
                .map(GrantedAuthority::getAuthority)
                .map(x -> x.substring(5))
                .toList();

        AtomicBoolean hasPermissionFlg = new AtomicBoolean(false);

        authorities.forEach(x -> {
                Permission existsPermissions = Permission.parse(x);
                if (objectName.equalsIgnoreCase(existsPermissions.domain()) && accessType.equalsIgnoreCase(existsPermissions.operation()))
                    hasPermissionFlg.set(true);
        });


        return hasPermissionFlg.get();
    }

    private boolean forBasicAuth(Authentication authentication, Serializable targetId, String targetType, Object permission){
        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
        String objectName = (String) targetId;
        String accessType = (String) permission;
        String userName = userDetails.getUsername();

        if (userDetails.isAdmin())
            return true;

        if (targetType.equals("user"))
            return objectName.equals(userName);
        if (targetType.equals("domain")) {
            if (objectName == null)
                return false;
            else
                return getUserPermissionService.userCanReadDomain(userName, objectName, accessType);
        } else return false;
    }
}
