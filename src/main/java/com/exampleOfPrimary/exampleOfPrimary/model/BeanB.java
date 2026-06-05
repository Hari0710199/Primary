package com.exampleOfPrimary.exampleOfPrimary.model;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

/*Explanation:
In the above example, both BeanA and BeanB implement the MyService interface.
Since BeanB is annotated with @Primary, it will be injected into MyController by default.
If you want to use BeanA instead, you can explicitly specify it using @Qualifier: 

*So you can find both @Qualifier and @Primary are telling Spring to use the specific bean 
*when multiple candidates are qualified to autowire. But @Qualifier is more specific and 
*has high priority. So when both @Qualifier and @Primary are found, @Primary will be 
*ignored.
*when you find more than one beans that both can be autowired, please use the primary one as your first choose." So, Spring will pick bean1 to autowire to BeanService
*/
@Component
@Primary
public class BeanB implements MyService {
	@Override
	public String serve() {
		return "BeanB is serving!";
	}
}
