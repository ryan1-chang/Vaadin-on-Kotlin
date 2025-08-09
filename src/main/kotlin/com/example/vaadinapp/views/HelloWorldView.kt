package com.example.vaadinapp.views

import com.vaadin.flow.component.button.Button
import com.vaadin.flow.component.button.ButtonVariant
import com.vaadin.flow.component.html.H1
import com.vaadin.flow.component.html.Paragraph
import com.vaadin.flow.component.notification.Notification
import com.vaadin.flow.component.orderedlayout.VerticalLayout
import com.vaadin.flow.component.orderedlayout.FlexComponent
import com.vaadin.flow.component.textfield.TextField
import com.vaadin.flow.router.Route

@Route("")
class HelloWorldView : VerticalLayout() {
    
    private val nameField = TextField("請輸入您的姓名")
    private val greetButton = Button("打招呼")
    private val greeting = Paragraph()
    
    init {
        setupLayout()
        setupComponents()
        setupEventListeners()
    }
    
    private fun setupLayout() {
        setSizeFull()
        justifyContentMode = FlexComponent.JustifyContentMode.CENTER
        defaultHorizontalComponentAlignment = FlexComponent.Alignment.CENTER
    }
    
    private fun setupComponents() {
        val title = H1("🎉 Vaadin-on-Kotlin Hello World 🎉")
        
        nameField.apply {
            placeholder = "例如：小明"
            width = "300px"
        }
        
        greetButton.apply {
            addThemeVariants(ButtonVariant.LUMO_PRIMARY)
            width = "300px"
        }
        
        greeting.apply {
            style.set("font-size", "1.2em")
            style.set("color", "var(--lumo-primary-color)")
            style.set("font-weight", "bold")
        }
        
        add(title, nameField, greetButton, greeting)
    }
    
    private fun setupEventListeners() {
        greetButton.addClickListener {
            val name = nameField.value.trim()
            if (name.isNotBlank()) {
                greeting.text = "您好，$name！歡迎使用 Vaadin-on-Kotlin！ 🚀"
                Notification.show("成功打招呼！", 3000, Notification.Position.TOP_CENTER)
            } else {
                Notification.show("請輸入您的姓名", 3000, Notification.Position.MIDDLE)
                nameField.focus()
            }
        }
        
        // Enter 鍵觸發按鈕點擊
        nameField.addKeyPressListener { event ->
            if (event.key.matches("Enter")) {
                greetButton.click()
            }
        }
    }
}
