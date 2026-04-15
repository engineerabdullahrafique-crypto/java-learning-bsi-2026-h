package service;

import dal.PhoneDaoImpl;
import dao.PhoneDao;
import dto.PhoneDto;
import dto.ProductDto;
import entity.Phone;

public class PhoneServiceImpl implements PhoneService{
    private PhoneDao phoneDao = new PhoneDaoImpl();
    private ProductService productService = new ProductServiceImpl();

    @Override
    public void add(PhoneDto phoneDto) {
        Phone phone = new Phone();
        phone.setName(phoneDto.getProductDto().getName());
        phone.setPrice(phoneDto.getProductDto().getPrice());
        phone.setDefective(phoneDto.getProductDto().getDefective());
        phone.setProductBrand(phoneDto.getProductDto().getProductBrand());
        phone.setProductType(phoneDto.getProductDto().getProductType());
        phone.setQuantity(phoneDto.getProductDto().getQuantity());
        phone.setWarranty(phoneDto.getProductDto().getWarranty());
        phone.setCameraMP(phoneDto.getCameraMP());
        phone.setBatteryCapacity(phoneDto.getBatteryCapacity());
        phone.setScreenSize(phoneDto.getScreenSize());
        phone.setBatteryCapacity(phoneDto.getBatteryCapacity());
        phone.setCameraMP(phoneDto.getCameraMP());
        phone.setScreenSize(phoneDto.getScreenSize());
        phoneDao.insert(phone);
    }

    @Override
    public void update(Long id, PhoneDto phoneDto) {
        ProductDto check = productService.searchById(id);
        if (check == null) {
            System.out.println("No product found with this Id: " + id);
            return;
        }
        Phone phone = new Phone();
        phone.setName(phoneDto.getProductDto().getName());
        phone.setPrice(phoneDto.getProductDto().getPrice());
        phone.setDefective(phoneDto.getProductDto().getDefective());
        phone.setProductBrand(phoneDto.getProductDto().getProductBrand());
        phone.setProductType(phoneDto.getProductDto().getProductType());
        phone.setQuantity(phoneDto.getProductDto().getQuantity());
        phone.setWarranty(phoneDto.getProductDto().getWarranty());
        phone.setCameraMP(phoneDto.getCameraMP());
        phone.setBatteryCapacity(phoneDto.getBatteryCapacity());
        phone.setScreenSize(phoneDto.getScreenSize());
        phone.setBatteryCapacity(phoneDto.getBatteryCapacity());
        phone.setCameraMP(phoneDto.getCameraMP());
        phone.setScreenSize(phoneDto.getScreenSize());
        phoneDao.update(phone);
    }
}
