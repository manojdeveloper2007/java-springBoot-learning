# First stage of Spring boot

#### About this branch
<p>In this branch , How actually spring manage beans and how different types of bean scopes work.</p>

## Technology

<ul>
<li>Java</li>
<li>Spring boot</li>
</ul>

## Bean Lifecycle
![Bean lifecycle](docs/bean.drawio.png)

## Two types of create beans
<ul>
<li>@Component</li>
<li>@Configuration and @Bean</li>
</ul>

## Component Scan
<p>
After Ioc Container create,@ComponentScan scan component and create,it only create main application package files
</p>

## Scope of Bean
<ul>
<li>singleton</li>
<li>prototype</li>
<li>request</li>
<li>session</li>
</ul>


